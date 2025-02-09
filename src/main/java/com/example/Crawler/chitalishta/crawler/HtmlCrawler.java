package com.example.Crawler.chitalishta.crawler;

import com.example.Crawler.chitalishta.entity.Chitalishte;
import com.example.Crawler.chitalishta.map.ChitalishteMapper;
import com.example.Crawler.chitalishta.repository.ChitalishteRepository;
import com.example.Crawler.chitalishta.repository.InformationCardRepository;
import com.example.Crawler.chitalishta.service.ExtractChitalishtaDataService;
import edu.uci.ics.crawler4j.crawler.Page;
import edu.uci.ics.crawler4j.crawler.WebCrawler;
import edu.uci.ics.crawler4j.parser.HtmlParseData;
import edu.uci.ics.crawler4j.url.WebURL;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class HtmlCrawler extends WebCrawler {

    private final ChitalishteRepository chitalishteRepository;
    private final InformationCardRepository informationCardRepository;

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

                if (matcher.find()) {
                    //TODO - this should have been filtered by shouldVisit() but while debugging still was showing for invalid URLs
                    Map<String, String> data = ExtractChitalishtaDataService.extractMainData(html);
                    logger.info("data: " + data);

                    Chitalishte newChitalishte = ChitalishteMapper.toEntity(data);
//                    chitalishteRepository.save(newChitalishte);
                } else if (url.startsWith("https://chitalishta.com/community/card/")) {
                    Map<String, String> data = ExtractChitalishtaDataService.extractCardData(html);
                    Map<String, String> sortedData = new TreeMap<>(data);
                    logger.info("data: " + data);
                    logger.info("sortedData: " + sortedData);
                }
            }
        }
    }
}
