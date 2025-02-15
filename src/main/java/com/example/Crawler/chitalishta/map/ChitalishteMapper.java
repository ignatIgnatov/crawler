package com.example.Crawler.chitalishta.map;

import com.example.Crawler.chitalishta.entity.Chitalishte;
import java.util.Map;

public class ChitalishteMapper {
    public static Chitalishte toEntity(Map<String, String> map){
        Chitalishte chitalishte = new Chitalishte();
        chitalishte.setChitalishtaUrl(map.get("url"));
        chitalishte.setStatus(map.get("Статус"));
        chitalishte.setRegistrationNumber(Integer.parseInt(map.get("Регистрационен №")));
        chitalishte.setName(map.get("Име на читалище"));
        chitalishte.setRegion(map.get("Област"));
        chitalishte.setMunicipality(map.get("Община"));
        chitalishte.setTown(map.get("Град/село"));
        chitalishte.setAddress(map.get("Адрес"));
        chitalishte.setBulstat(map.get("Булстат"));
        chitalishte.setUrlToLibrariesSite(map.get("Връзка към сайт библиотеки"));
        chitalishte.setPhone(map.get("Телефон"));
        chitalishte.setEmail(map.get("E-mail"));
        chitalishte.setChairman(map.get("Председател"));
        chitalishte.setSecretary(map.get("Секретар"));

        return chitalishte;
    }
}
