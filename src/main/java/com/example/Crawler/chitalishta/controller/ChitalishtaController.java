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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/chitalishta")
public class ChitalishtaController {
    private final HtmlCrawlerFactory htmlCrawlerFactory;

    @GetMapping()
    public String crawSinglePage() throws Exception {
        String crawlStorageFolder = "/data/crawl/root";
        int numberOfCrawlers = 8;
        int maxDepthOfCrawling = 1; // Set the maximum depth of crawling

        CrawlConfig config = new CrawlConfig();
        config.setCrawlStorageFolder(crawlStorageFolder);
        config.setMaxDepthOfCrawling(maxDepthOfCrawling);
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
        //TODO int a = 28 - for all regions
//        controller.addSeed("https://chitalishta.com/community/3430/3422");
//        controller.addSeed("https://chitalishta.com/community/3300/3300");
//        controller.addSeed("https://chitalishta.com/community/2623/2938");
//        controller.addSeed("https://chitalishta.com/community/2469/2767");
//        controller.addSeed("https://chitalishta.com/community/709/769");

        for (int a = 1; a <= 28; a++) {
            for (int i = 0; i <= 200; i+=40) {
                controller.addSeed("https://chitalishta.com/regions/list/1/&region_id=" + a + "&community_id=&city_id=&bulstat=&reg_num=&name=&?region_id=2&&sql_which=" + i);
            }
        }


        // The factory which creates instances of crawlers.
        CrawlController.WebCrawlerFactory<HtmlCrawler> factory = htmlCrawlerFactory::createHtmlCrawler;

        // Start the crawl. This is a blocking operation, meaning that your code
        // will reach the line after this only when crawling is finished.
        controller.start(factory, numberOfCrawlers);

        return "chitalishta.com crawling finished!";
    }
}
