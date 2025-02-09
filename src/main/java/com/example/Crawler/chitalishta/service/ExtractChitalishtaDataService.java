package com.example.Crawler.chitalishta.service;

import java.util.HashMap;
import java.util.Map;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

@Service
public class ExtractChitalishtaDataService {

    public static Map<String, String> extractMainData(String html) {
        Document doc = Jsoup.parse(html);
        Map<String, String> data = new HashMap<>();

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
        Element linkElement = doc.selectFirst("a[href]");
        if (linkElement != null) {
            data.put("Връзка към сайт библиотеки", linkElement.attr("abs:href")); // Use abs:href for absolute URL
        }

        return data;
    }

//    public static Map<String, String> extractCardData(String html) {
//        Map<String, String> dataMap = new HashMap<>();
//        Document doc = Jsoup.parse(html);
//
//        // Select all relevant elements, including textareas for context
//        Elements inputs = doc.select("input[type=text], textarea");
//
//        String lastTextAreaPlaceholder = null; // To store the last encountered textarea placeholder
//        for (Element input : inputs) {
//            String value = input.val().trim();
//            String label = null;
//
//            if (input.tagName().equals("textarea")) {
//                // If it's a textarea, update the last seen placeholder
//                if (input.hasAttr("placeholder")) {
//                    lastTextAreaPlaceholder = input.attr("placeholder").trim();
//                }
//            } else if (input.tagName().equals("input")) {
//                // It's an input element, check for numeric value and no placeholder
//                if (value.matches("\\d+") && !input.hasAttr("placeholder")) {
//                    // If no placeholder, use the last seen textarea placeholder
//                    if (lastTextAreaPlaceholder != null) {
//                        label = "Numeric " + lastTextAreaPlaceholder;
//                    }
//                } else if (input.hasAttr("placeholder")) {
//                    // Regular input handling with placeholder
//                    label = input.attr("placeholder").trim();
//                }
//
//                if (label != null && !label.isEmpty()) {
//                    dataMap.put(label, value);
//                }
//            }
//        }
//
//        return dataMap;
//    }


    public static Map<String, String> extractCardData(String html) {
        Map<String, String> dataMap = new HashMap<>();
        Document doc = Jsoup.parse(html);

        // Select all input elements that have a type attribute set to 'text'
        Elements inputs = doc.select("input[type=text], textarea");

        System.out.println("============ start extractCardData ===============");
        int i = 0;
        for (Element input : inputs) {
            String value = input.val().trim();
            String nameAttribute = input.attr("name");

            if (nameAttribute != null && !nameAttribute.isEmpty()) {
                dataMap.put(nameAttribute, value);
            }
        }
        System.out.println("============ end extractCardData ===============");
        return dataMap;
    }

    private static String getLabelOrPlaceholder(Element input) {
        // First, try to find a label directly associated by id or within the same container
        String labelByFor = findLabelByFor(input);
        if (labelByFor != null) {
            return labelByFor;
        }

        // If no label is found, use the placeholder attribute if it exists
        if (input.hasAttr("placeholder")) {
            String placeholder = input.attr("placeholder").trim();
            System.out.println("placeholder found (" + input.attr("placeholder").trim().isEmpty() + "), length = " + input.attr("placeholder").trim().length() + ": " + input.attr("placeholder").trim());
            if(input.attr("placeholder").trim().length() > 0){
                return input.attr("placeholder").trim();
            }
        }

        // Finally, search within the DOM for any nearby text that might serve as a label
        return findNearbyLabel(input);
    }

    private static String findLabelByFor(Element input) {
        // This method assumes there's an 'id' on the input and a corresponding 'for' attribute on a label
        if (input.hasAttr("id")) {
            String id = input.id();
            Elements labels = input.ownerDocument().select("label[for=" + id + "]");
            if (!labels.isEmpty()) {
                return labels.first().text().trim();
            }
        }
        return null;
    }

    private static String findNearbyLabel(Element input) {
        System.out.println("start findNearbyLabel");
        // Look for preceding text elements that might act as labels
        Elements previousElements = input.parent().children().select("label, span, textarea");
        if (!previousElements.isEmpty()) {
            System.out.println("findNearbyLabel - previousElements not empty. Returned value: " + previousElements.first().text().trim());
            return previousElements.first().text().trim();
        }
        Element previous = input.previousElementSibling();
        while (previous != null) {
            if (!previous.text().trim().isEmpty()) {
                System.out.println("findNearbyLabel - found: " + previous.text().trim());
                return previous.text().trim();
            }
            previous = previous.previousElementSibling();
        }
        System.out.println("findNearbyLabel - NOT found :(");
        return null;
    }


}
