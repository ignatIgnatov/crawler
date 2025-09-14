package com.example.Crawler.chitalishta.crawler;

import com.example.Crawler.chitalishta.entity.Chitalishte;
import com.example.Crawler.chitalishta.entity.InformationCard;
import com.example.Crawler.chitalishta.map.ChitalishteMapper;
import com.example.Crawler.chitalishta.map.InformationCardMapper;
import com.example.Crawler.chitalishta.repository.ChitalishteRepository;
import com.example.Crawler.chitalishta.repository.InformationCardRepository;
import com.example.Crawler.chitalishta.service.ExtractChitalishtaDataService;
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
public class HtmlCrawler extends WebCrawler {
    protected static final Logger logger = LoggerFactory.getLogger(WebCrawler.class);

    private final ChitalishteRepository chitalishteRepository;
    private final InformationCardRepository informationCardRepository;
    private final InformationCardMapper informationCardMapper;

    private final static Pattern EXCLUSIONS
        = Pattern.compile(".*(\\.(css|js|xml|gif|jpg|png|mp3|mp4|zip|gz|pdf))$");

    @Override
    public boolean shouldVisit(Page referringPage, WebURL url) {
        System.out.println("START shouldVisit()--------------------");
        String urlString = url.getURL().toLowerCase();
        System.out.println("urlString = " + urlString);
        String patternString = "^https://chitalishta\\.com/community/\\d+/\\d+$";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(urlString);

        // Check if the URL matches the desired pattern
        if (urlString.startsWith("https://chitalishta.com/community/")) {
            if (matcher.find()) {
                System.out.println("shouldVisit()-------------------- matcher.found == true");
                return true;//TODO - here should be true
            } else if (urlString.startsWith("https://chitalishta.com/community/card/")) {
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

        String patternString = "^https://chitalishta\\.com/community/\\d+/\\d+$";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(url);
        if (url.startsWith("https://chitalishta.com/community/")) {
            if (page.getParseData() instanceof HtmlParseData) {
                HtmlParseData htmlParseData = (HtmlParseData) page.getParseData();
                String html = htmlParseData.getHtml();

                if (matcher.matches()) {
                    //TODO - this should have been filtered by shouldVisit() but while debugging still was showing for invalid URLs
                    Document doc = Jsoup.parse(html, url);
                    Elements links = doc.select("a[href^='/community/card/']");
                    for (Element link : links) {
                        String cardUrl = link.absUrl("href");
                        // Make sure to get the absolute URL
                        this.getMyController().addSeed(cardUrl);
                    }

                    Map<String, String> data = ExtractChitalishtaDataService.extractMainData(html, url);
                    logger.info("data: " + data);
                    Chitalishte newChitalishte = ChitalishteMapper.toEntity(data);
                    saveWithUniqueBulstat(newChitalishte);
                } else if (url.startsWith("https://chitalishta.com/community/card/")) {
                    Map<String, String> data = ExtractChitalishtaDataService.extractCardData(html, url);
                    logger.info("data: " + data);
                    InformationCard informationCard = informationCardMapper.toEntity(data);
                    logger.info("information card: " + informationCard);
                    saveIfInfoCardNotExist(informationCard);
                }
            }
        }
    }

    private void saveWithUniqueBulstat(Chitalishte chitalishte) {
        boolean shouldSaveInDb = true;
        if(chitalishte.getBulstat() != null && !chitalishte.getBulstat().isEmpty()) {
            Optional<Chitalishte> optionalChitalishte = chitalishteRepository.findByBulstat(chitalishte.getBulstat());
            if(!optionalChitalishte.isEmpty()) {
                Optional<Chitalishte> chitalishteByUrl = chitalishteRepository.findByChitalishtaUrl(chitalishte.getChitalishtaUrl());
                if(chitalishteByUrl.isEmpty()) {
                    //This chitalishte is not in our DB and there is bulstat duplication chitalishta.com
                    chitalishte.setBulstat(chitalishte.getBulstat() + "(1)");
                } else {
                    //We already have this record for chitalishte in our DB (probably we are running the crawling again)
                    shouldSaveInDb = false;
                }
            }
        } else {
            chitalishte.setBulstat("липсващ-" + chitalishte.getRegistrationNumber());
        }

        if(shouldSaveInDb) {
            chitalishteRepository.save(chitalishte);
        }
    }

    private void saveIfInfoCardNotExist(InformationCard informationCard) {
        if(informationCard.getBulstat() != null && informationCard.getYear() != 0) {
            Optional<InformationCard> optionalInformationCard = informationCardRepository.findByBulstatAndYear(informationCard.getBulstat(), informationCard.getYear());
            if(optionalInformationCard.isEmpty()) {
                informationCardRepository.save(informationCard);
            }
        }
    }
}
