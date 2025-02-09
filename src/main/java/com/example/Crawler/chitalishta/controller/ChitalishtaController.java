package com.example.Crawler.chitalishta.controller;

import com.example.Crawler.chitalishta.crawler.HtmlCrawler;
import com.example.Crawler.chitalishta.factory.HtmlCrawlerFactory;
import edu.uci.ics.crawler4j.crawler.CrawlConfig;
import edu.uci.ics.crawler4j.crawler.CrawlController;
import edu.uci.ics.crawler4j.fetcher.PageFetcher;
import edu.uci.ics.crawler4j.robotstxt.RobotstxtConfig;
import edu.uci.ics.crawler4j.robotstxt.RobotstxtServer;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/chitalishta")
public class ChitalishtaController {
    private final HtmlCrawlerFactory htmlCrawlerFactory;

    @GetMapping()
    public String crawSinglePage() throws Exception {
        String crawlStorageFolder = "/data/crawl/root";
        int numberOfCrawlers = 2;
        int maxDepthOfCrawling = 5; // Set the maximum depth of crawling
        int maxPagesToFetch = 60; // Set the maximum number of pages to fetch

        CrawlConfig config = new CrawlConfig();
        config.setCrawlStorageFolder(crawlStorageFolder);
        config.setMaxDepthOfCrawling(maxDepthOfCrawling);
        config.setMaxPagesToFetch(maxPagesToFetch);

        // Instantiate the controller for this crawl.
        PageFetcher pageFetcher = new PageFetcher(config);
        RobotstxtConfig robotstxtConfig = new RobotstxtConfig();
        RobotstxtServer robotstxtServer = new RobotstxtServer(robotstxtConfig, pageFetcher);
        CrawlController controller = new CrawlController(config, pageFetcher, robotstxtServer);

        // For each crawl, you need to add some seed urls. These are the first
        // URLs that are fetched and then the crawler starts following links
        // which are found in these pages
//        String devbgCompaniesSizeParameter = getDevbgCompaniesSizeParameter(companiesSize);//TODO - make it област ИД 1-28
        controller.addSeed("https://chitalishta.com/regions/list/1/?region_id=2&community_id=&city_id=&bulstat=&reg_num=&name=");

        // The factory which creates instances of crawlers.
        CrawlController.WebCrawlerFactory<HtmlCrawler> factory = htmlCrawlerFactory::createHtmlCrawler;

        // Start the crawl. This is a blocking operation, meaning that your code
        // will reach the line after this only when crawling is finished.
        controller.start(factory, numberOfCrawlers);

        return "chitalishta.com crawling finished!";
    }

    private String getDevbgCompaniesSizeParameter(String companiesSize) {
        switch (companiesSize) {
            case "micro": return "1-9";
            case "small": return "10-30";
            case "medium": return "31-70";
            default: return "70";
        }
    }
}
