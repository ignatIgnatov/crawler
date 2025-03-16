package com.example.Crawler.chitalishta.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

@Service
public class ExtractLibraryDataService {

    public static Map<String, String> extractMainData(String html, String url) {
        Map<String, String> data = new HashMap<>();
        data.put("url", url);
        Document doc = Jsoup.parse(html);

        Elements rows = doc.select("div label").parents();
        for (Element row : rows) {
            System.out.println(row);
            List<Node> nodes = row.childNodes();
            if(nodes.size() >= 3 && nodes.size() <= 5){
                if(nodes.size() == 4 && row.toString().contains("Наименование на библиотека")){
                    data.put("name", nodes.get(3).toString().replaceAll("</?b>", "").trim());
                } else if (row.toString().contains("Регистрационен номер")) {
                    data.put("registrationNumber", nodes.get(3).toString().trim());
                } else if (row.toString().contains("Област")) {
                    data.put("region", nodes.get(2).toString());
                } else if (row.toString().contains("Община")) {
                    data.put("municipality", nodes.get(2).toString());
                } else if (row.toString().contains("Град/село")) {
                    data.put("town", nodes.get(2).toString());
                } else if (row.toString().contains("Адрес на управление")) {
                    data.put("address", nodes.get(2).toString());
                } else if (row.toString().contains("Булстат")) {
                    data.put("bulstat", nodes.get(2).toString());
                } else if (row.toString().contains("Телефон")) {
                    data.put("phone", nodes.get(2).toString());
                } else if (row.toString().contains("Email")) {
                    data.put("email", nodes.get(2).toString());
                } else if (row.toString().contains("Директор/Председател на читалищното настоятелство")) {
                    data.put("chairman", nodes.get(2).toString());
                }
            }

         }

        return data;
    }

    public static Map<String, String> extractCardData(String html, String url) {
        Map<String, String> data = new HashMap<>();
        data.put("url", url);
        Document doc = Jsoup.parse(html);

        // Select all input elements that have a type attribute set to 'text'
        Elements rows = doc.select("div label").parents();

        for (Element row : rows) {
            System.out.println(row);
            List<Node> nodes = row.childNodes();
            if(nodes.size() >= 3 && nodes.size() <= 5){
                if(nodes.size() == 4 && row.toString().contains("Наименование на библиотека")){
                    data.put("name", nodes.get(3).toString().replaceAll("</?b>", "").trim());
                } else if (row.toString().contains("За Година")) {
                    data.put("year", nodes.get(3).toString().trim());
                } else if (row.toString().contains("Област")) {
                    data.put("region", nodes.get(2).toString());
                } else if (row.toString().contains("Община")) {
                    data.put("municipality", nodes.get(2).toString());
                } else if (row.toString().contains("Град/село")) {
                    data.put("town", nodes.get(2).toString());
                } else if (row.toString().contains("Адрес на управление")) {
                    data.put("address", nodes.get(2).toString());
                } else if (row.toString().contains("Булстат")) {
                    data.put("bulstat", nodes.get(2).toString());
                } else if (row.toString().contains("Телефон")) {
                    data.put("phone", nodes.get(2).toString());
                } else if (row.toString().contains("Email")) {
                    data.put("email", nodes.get(2).toString());
                } else if (row.toString().contains("Директор/Председател на читалищното настоятелство")) {
                    data.put("chairman", nodes.get(2).toString());
                }
            }

        }

        return data;
    }
}
