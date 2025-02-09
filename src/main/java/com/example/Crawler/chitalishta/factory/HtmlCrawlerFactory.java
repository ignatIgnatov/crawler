package com.example.Crawler.chitalishta.factory;

import com.example.Crawler.chitalishta.crawler.HtmlCrawler;
import com.example.Crawler.chitalishta.repository.ChitalishteRepository;
import com.example.Crawler.chitalishta.repository.InformationCardRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class HtmlCrawlerFactory {

    private final ChitalishteRepository chitalishteRepository;
    private final InformationCardRepository informationCardRepository;

    public HtmlCrawler createHtmlCrawler() {
        return new HtmlCrawler(chitalishteRepository, informationCardRepository);
    }
}
