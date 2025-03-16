package com.example.Crawler.chitalishta.controller;

import com.example.Crawler.chitalishta.crawler.LibrariesHtmlCrawler;
import com.example.Crawler.chitalishta.factory.LibrariesHtmlCrawlerFactory;
import edu.uci.ics.crawler4j.crawler.CrawlConfig;
import edu.uci.ics.crawler4j.crawler.CrawlController;
import edu.uci.ics.crawler4j.fetcher.PageFetcher;
import edu.uci.ics.crawler4j.robotstxt.RobotstxtConfig;
import edu.uci.ics.crawler4j.robotstxt.RobotstxtServer;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/libraries")
public class LibrariesController {
    private final LibrariesHtmlCrawlerFactory librariesHtmlCrawlerFactory;

    @GetMapping()
    public String crawSinglePage() throws Exception {
        String crawlStorageFolder = "/data/crawl/root";
        int numberOfCrawlers = 8;
        int maxDepthOfCrawling = 1; // Set the maximum depth of crawling
        int maxPagesToFetch = 600; // Set the maximum number of pages to fetch

        CrawlConfig config = new CrawlConfig();
        config.setCrawlStorageFolder(crawlStorageFolder);
        config.setMaxDepthOfCrawling(maxDepthOfCrawling);
//        config.setMaxPagesToFetch(maxPagesToFetch);
        config.setPolitenessDelay(1000);
        config.setIncludeBinaryContentInCrawling(false);

        // Instantiate the controller for this crawl.
        PageFetcher pageFetcher = new PageFetcher(config);
        RobotstxtConfig robotstxtConfig = new RobotstxtConfig();
        RobotstxtServer robotstxtServer = new RobotstxtServer(robotstxtConfig, pageFetcher);
        CrawlController controller = new CrawlController(config, pageFetcher, robotstxtServer);

        // For each crawl, you need to add some seed urls. These are the first
        // URLs that are fetched and then the crawler starts following links
        // which are found in these pages
//        String devbgCompaniesSizeParameter = getDevbgCompaniesSizeParameter(companiesSize);//TODO - make it област ИД 1-28
        controller.addSeed("https://bibliobg.com/regions");

        // The factory which creates instances of crawlers.
        CrawlController.WebCrawlerFactory<LibrariesHtmlCrawler> factory = librariesHtmlCrawlerFactory::createLibraryHtmlCrawler;

        // Start the crawl. This is a blocking operation, meaning that your code
        // will reach the line after this only when crawling is finished.
        controller.start(factory, numberOfCrawlers);

        return "bibliobg.com crawling finished!";
    }
}
