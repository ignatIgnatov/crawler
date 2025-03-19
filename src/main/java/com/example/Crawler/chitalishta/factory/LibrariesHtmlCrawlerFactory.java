package com.example.Crawler.chitalishta.factory;

import com.example.Crawler.chitalishta.crawler.LibrariesHtmlCrawler;
import com.example.Crawler.chitalishta.map.LibraryInformationCardMapper;
import com.example.Crawler.chitalishta.repository.LibraryInformationCardRepository;
import com.example.Crawler.chitalishta.repository.LibraryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class LibrariesHtmlCrawlerFactory {

    private final LibraryRepository libraryRepository;
    private final LibraryInformationCardRepository libraryInformationCardRepository;
    private final LibraryInformationCardMapper libraryInformationCardMapper;

    public LibrariesHtmlCrawler createLibraryHtmlCrawler() {
        return new LibrariesHtmlCrawler(libraryRepository, libraryInformationCardRepository, libraryInformationCardMapper);
    }
}
