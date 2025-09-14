package com.example.Crawler.chitalishta.crawler;

import com.example.Crawler.chitalishta.entity.Library;
import com.example.Crawler.chitalishta.entity.LibraryInformationCard;
import com.example.Crawler.chitalishta.map.LibraryInformationCardMapper;
import com.example.Crawler.chitalishta.map.LibraryMapper;
import com.example.Crawler.chitalishta.repository.LibraryInformationCardRepository;
import com.example.Crawler.chitalishta.repository.LibraryRepository;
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
        String urlString = url.getURL().toLowerCase();
        String patternString = "^https://bibliobg\\.com/community/\\d+/\\d+$";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(urlString);

        // Check if the URL matches the desired pattern
        if (urlString.startsWith("https://bibliobg.com/community/")) {
            if (matcher.find()) {
                return true;
            } else if (urlString.startsWith("https://bibliobg.com/community/card/")) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void visit(Page page) {
        String url = page.getWebURL().getURL();

        String patternString = "^https://bibliobg\\.com/community/\\d+/\\d+$";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(url);
        if (url.startsWith("https://bibliobg.com/community/")) {
            if (page.getParseData() instanceof HtmlParseData) {
                HtmlParseData htmlParseData = (HtmlParseData) page.getParseData();
                String html = htmlParseData.getHtml();

                if (matcher.find()) {
                    Document doc = Jsoup.parse(html, url);
                    Elements links = doc.select("a[href^='/community/card/']");
                    for (Element link : links) {
                        String cardUrl = link.absUrl("href");
                        // Make sure to get the absolute URL
                        this.getMyController().addSeed(cardUrl);
                    }

                    Map<String, String> data = ExtractLibraryDataService.extractMainData(html, url);
                    Library newLibrary = LibraryMapper.toEntity(data);
                    logger.info("library: " + newLibrary);
                    saveIfLibraryNotExist(newLibrary);
                } else if (url.startsWith("https://bibliobg.com/community/card/")) {
                    Map<String, String> data = ExtractLibraryDataService.extractCardData(html, url);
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

    private void saveIfInfoCardNotExist(LibraryInformationCard informationCard) {
        if(informationCard.getBulstat() != null && informationCard.getYear() != 0) {
            Optional<LibraryInformationCard> optionalInformationCard = libraryInformationCardRepository.findByBulstatAndYear(informationCard.getBulstat(), informationCard.getYear());
            if(optionalInformationCard.isEmpty()) {
                libraryInformationCardRepository.save(informationCard);
            }
        }
    }
}
