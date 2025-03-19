package com.example.Crawler.chitalishta.crawler;

import com.example.Crawler.chitalishta.entity.Chitalishte;
import com.example.Crawler.chitalishta.entity.Library;
import com.example.Crawler.chitalishta.entity.LibraryInformationCard;
import com.example.Crawler.chitalishta.map.ChitalishteMapper;
import com.example.Crawler.chitalishta.map.LibraryInformationCardMapper;
import com.example.Crawler.chitalishta.map.LibraryMapper;
import com.example.Crawler.chitalishta.repository.LibraryInformationCardRepository;
import com.example.Crawler.chitalishta.repository.LibraryRepository;
import com.example.Crawler.chitalishta.service.ExtractChitalishtaDataService;
import com.example.Crawler.chitalishta.service.ExtractLibraryDataService;
import edu.uci.ics.crawler4j.crawler.Page;
import edu.uci.ics.crawler4j.crawler.WebCrawler;
import edu.uci.ics.crawler4j.parser.HtmlParseData;
import edu.uci.ics.crawler4j.url.WebURL;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.AllArgsConstructor;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class LibrariesHtmlCrawler extends WebCrawler {
    protected static final Logger logger = LoggerFactory.getLogger(WebCrawler.class);

    private final LibraryRepository libraryRepository;
    private final LibraryInformationCardRepository libraryInformationCardRepository;
    private final LibraryInformationCardMapper libraryInformationCardMapper;

    private final static Pattern EXCLUSIONS
        = Pattern.compile(".*(\\.(css|js|xml|gif|jpg|png|mp3|mp4|zip|gz|pdf))$");

    @Override
    public boolean shouldVisit(Page referringPage, WebURL url) {
        System.out.println("START shouldVisit()--------------------");
        String urlString = url.getURL().toLowerCase();
        System.out.println("urlString = " + urlString);
        String patternString = "^https://bibliobg\\.com/community/\\d+/\\d+$";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(urlString);

        // Check if the URL matches the desired pattern
        if (urlString.startsWith("https://bibliobg.com/community/")) {
            if (matcher.find()) {
                System.out.println("shouldVisit()-------------------- matcher.found == true");
                return true;//TODO - here should be true
            } else if (urlString.startsWith("https://bibliobg.com/community/card/")) {
                System.out.println("shouldVisit()-------------------- community/card == true");
                return true;
            }
        }

        System.out.println("shouldVisit()--------------------: false");
        return false;
    }

    @Override
    public void visit(Page page) {
        System.out.println("START visit()------------------------");
        String url = page.getWebURL().getURL();
        System.out.println("url = " + url);

        String patternString = "^https://bibliobg\\.com/community/\\d+/\\d+$";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(url);
        if (url.startsWith("https://bibliobg.com/community/")) {
            if (page.getParseData() instanceof HtmlParseData) {
                HtmlParseData htmlParseData = (HtmlParseData) page.getParseData();
                String html = htmlParseData.getHtml();

                if (matcher.find()) {
                    //TODO - this should have been filtered by shouldVisit() but while debugging still was showing for invalid URLs
                    Document doc = Jsoup.parse(html, url);
                    Elements links = doc.select("a[href^='/community/card/']");
                    for (Element link : links) {
                        String cardUrl = link.absUrl("href");
                        // Make sure to get the absolute URL
                        this.getMyController().addSeed(cardUrl);
                    }

                    Map<String, String> data = ExtractLibraryDataService.extractMainData(html, url);
                    logger.info("library data: " + data);
                    Library newLibrary = LibraryMapper.toEntity(data);
                    logger.info("newLibrary: " + newLibrary);
                    saveIfLibraryNotExist(newLibrary);
                } else if (url.startsWith("https://bibliobg.com/community/card/")) {
                    Map<String, String> data = ExtractLibraryDataService.extractCardData(html, url);
                    logger.info("data: " + data);
                    LibraryInformationCard libraryInformationCard = libraryInformationCardMapper.toEntity(data);
                    logger.info("library information card: " + libraryInformationCard);
                    saveIfInfoCardNotExist(libraryInformationCard);
                }
            }
        }
    }

    private void saveIfLibraryNotExist(Library library) {
        if(library.getBulstat() != null) {
            Optional<Library> optionalLibrary = libraryRepository.findByBulstat(library.getBulstat());
            if(optionalLibrary.isEmpty()) {
                libraryRepository.save(library);
            }
        }
    }
//
    private void saveIfInfoCardNotExist(LibraryInformationCard informationCard) {
        if(informationCard.getBulstat() != null && informationCard.getYear() != 0) {
            Optional<LibraryInformationCard> optionalInformationCard = libraryInformationCardRepository.findByBulstatAndYear(informationCard.getBulstat(), informationCard.getYear());
            if(optionalInformationCard.isEmpty()) {
                libraryInformationCardRepository.save(informationCard);
            }
        }
    }
}
