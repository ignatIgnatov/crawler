package com.example.Crawler.chitalishta.service;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

@Service
public class ExtractChitalishtaDataService {

    public static Map<String, String> extractMainData(String html, String url) {
        Map<String, String> data = new HashMap<>();
        data.put("url", url);
        Document doc = Jsoup.parse(html);

        Elements rows = doc.select("table tr"); // Select all rows in the table

        for (Element row : rows) {
            Elements boldColumns = row.select("td.bold");
            if (!boldColumns.isEmpty()) {
                Element keyElement = boldColumns.first();
                Element valueElement = keyElement.nextElementSibling();
                if (valueElement != null) {
                    String key = keyElement.text().trim();
                    String value = valueElement.wholeText().trim(); // Changed from text() to wholeText()
                    data.put(key, value);
                }
            }
        }

        // Special handling for extracting the link as it requires getting the 'href' attribute
        Element linkElement = doc.select("td:contains(Връзка към сайт библиотеки) + td a").first();
        if (linkElement != null) {
            data.put("Връзка към сайт библиотеки", linkElement.attr("abs:href")); // Use abs:href for absolute URL
        }

        return data;
    }

    public static Map<String, String> extractCardData(String html, String url) {
        Map<String, String> dataMap = new HashMap<>();
        dataMap.put("url", url);
        Document doc = Jsoup.parse(html);

        // Select all input elements that have a type attribute set to 'text'
        Elements inputs = doc.select("input[type=text], textarea");

        for (Element input : inputs) {
            String value = input.val().trim();
            String nameAttribute = input.attr("name");

            if (nameAttribute != null && !nameAttribute.isEmpty()) {
                dataMap.put(nameAttribute, value);
            }
        }

        Elements h2Elements = doc.select("h2");
        if (!h2Elements.isEmpty()) {
            // Extract text from the first h2 element
            String title = h2Elements.first().text();
            Pattern pattern = Pattern.compile("\\d{4}");
            Matcher matcher = pattern.matcher(title);

            if (matcher.find()) {
                String year = matcher.group();
                dataMap.put("form[year]", year);
            }

        }
        return dataMap;
    }
}
