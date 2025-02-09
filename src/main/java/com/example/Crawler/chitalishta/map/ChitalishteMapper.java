package com.example.Crawler.chitalishta.map;

import com.example.Crawler.chitalishta.entity.Chitalishte;
import java.util.Map;

public class ChitalishteMapper {
    public static Chitalishte toEntity(Map<String, String> map){
        Chitalishte chitalishte = new Chitalishte();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if(entry.getKey().equals("Статус")){
                chitalishte.setStatus(entry.getValue());
            } else if (entry.getKey().equals("Регистрационен №")) {
                //TODO-try parse logic
                chitalishte.setRegistrationNumber(Integer.parseInt(entry.getValue()));
            } else if (entry.getKey().equals("Име на читалище")) {
                chitalishte.setName(entry.getValue());
            } else if (entry.getKey().equals("Област")) {
                chitalishte.setRegion(entry.getValue());
            } else if (entry.getKey().equals("Община")) {
                chitalishte.setMunicipality(entry.getValue());
            } else if (entry.getKey().equals("Град/село")) {
                chitalishte.setTown(entry.getValue());
            } else if (entry.getKey().equals("Адрес")) {
                chitalishte.setAddress(entry.getValue());
            } else if (entry.getKey().equals("Булстат")) {
                chitalishte.setBulstat(entry.getValue());
            } else if (entry.getKey().equals("Връзка към сайт библиотеки")) {
                chitalishte.setUrlToLibrariesSite(entry.getValue());
            } else if (entry.getKey().equals("Телефон")) {
                chitalishte.setPhone(entry.getValue());
            } else if (entry.getKey().equals("E-mail")) {
                chitalishte.setEmail(entry.getValue());
            } else if (entry.getKey().equals("Председател")) {
                chitalishte.setChairman(entry.getValue());
            } else if (entry.getKey().equals("Секретар")) {
                chitalishte.setSecretary(entry.getValue());
            }
        }

        return chitalishte;
    }
}
