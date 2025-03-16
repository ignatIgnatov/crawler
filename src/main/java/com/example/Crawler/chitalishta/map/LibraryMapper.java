package com.example.Crawler.chitalishta.map;

import com.example.Crawler.chitalishta.entity.Library;
import java.util.Map;

public class LibraryMapper {
    public static Library toEntity(Map<String, String> map){
        Library library = new Library();
        library.setName(map.get("name"));
        library.setRegistrationNumber(Integer.parseInt(map.get("registrationNumber")));
        library.setRegion(map.get("region"));
        library.setMunicipality(map.get("municipality"));
        library.setTown(map.get("town"));
        library.setAddress(map.get("address"));
        library.setBulstat(map.get("bulstat"));
        library.setPhone(map.get("phone"));
        library.setChairman(map.get("chairman"));

        return library;
    }
}
