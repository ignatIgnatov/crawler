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
                    data.put("bulstat", nodes.get(2).toString().trim());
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
        List<Node> allNodes = rows.get(1).childNodes();

        data.put("year", allNodes.get(37).childNode(2).toString().trim());
        data.put("townPopulation", allNodes.get(29).childNode(6).toString().replace("бр.", "").trim());
        data.put("totalMembersCount", allNodes.get(29).childNode(9).toString().replace("бр.", "").trim());
        data.put("membersUnder14", allNodes.get(29).childNode(12).toString().replace("бр.", "").trim());
        data.put("libraryUnits", allNodes.get(39).childNode(2).toString().replace("бр.", "").trim());
        data.put("newNonPeriodicLibraryUnits", allNodes.get(43).childNode(2).toString().replace("бр.", "").trim());
        data.put("newPeriodicLibraryUnits", allNodes.get(45).childNode(2).toString().replace("бр.", "").trim());
        data.put("borrowedBooks", allNodes.get(47).childNode(6).toString().replace("бр.", "").trim());
        data.put("borrowedEDocuments", allNodes.get(49).childNode(2).toString().replace("бр.", "").trim());

        data.put("borrowedOtherDocuments", allNodes.get(51).childNode(2).toString().replace("бр.", "").trim());
        data.put("visitsForHome", allNodes.get(53).childNode(6).toString().replace("бр.", "").trim());
        data.put("visitsChitalnya", allNodes.get(53).childNode(10).toString().replace("бр.", "").trim());
        data.put("internetAccess", allNodes.get(57).childNode(26).toString());
        data.put("computerAccessForUsers", allNodes.get(73).childNode(8).toString().replace("бр.", "").trim());
        data.put("computerAccessForLibrarians", allNodes.get(73).childNode(12).toString().replace("бр.", "").trim());
        data.put("participationsInRegionalProjects", allNodes.get(77).childNode(6).toString().replace("бр.", "").trim());
        data.put("participationsInNationalProjects", allNodes.get(77).childNode(14).toString().replace("бр.", "").trim());
        data.put("participationsInInternationalProjects", allNodes.get(77).childNode(22).toString().replace("бр.", "").trim());
        data.put("employeesCount", allNodes.get(79).childNode(6).toString().replace("бр.", "").trim());
        data.put("employeesWithHigherEducation", allNodes.get(79).childNode(12).toString().replace("бр.", "").trim());
        data.put("employeesWithSchoolEducation", allNodes.get(79).childNode(18).toString().replace("бр.", "").trim());
        data.put("employeesParticipationInTrainingsCount", allNodes.get(79).childNode(42).toString().replace("бр.", "").trim());
        data.put("employeesParticipationInTrainings", allNodes.get(79).childNode(50).toString());

        data.put("bulstat", allNodes.get(13).childNode(2).toString().trim());

        return data;
    }
}
