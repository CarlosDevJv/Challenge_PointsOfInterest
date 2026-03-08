package com.carlos.gps.service;

import com.carlos.gps.entities.POI;
import com.carlos.gps.repository.POIRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class POIService {
    @Autowired
    private POIRepository poiRepository;

    List<POI> poiList = new ArrayList<>();

    public void insertAll(List<POI> List){
        poiList.addAll(List);
        poiRepository.saveAll(List);
    }

    public void insert(POI poi){
        poiList.add(poi);
        poiRepository.save(poi);
    }


    public List<POI> planoCartesianoPOI(int x, int y){
        int pointX = 0;
        int pointY =0;

        List<POI> POIsProximidade = new ArrayList<>();
        for (int i = 0; i < poiList.size(); i++) {
            pointX = poiList.get(i).getCoordinateX();
            pointY = poiList.get(i).getCoordinateY();
            if (form(pointX, pointY, x, y) <= 10.00){
                POIsProximidade.add(poiList.get(i));
            }
        }
        return POIsProximidade;
    }
    public static Double form(int pointX, int pointY, int userX, int userY){
        double form;
        return form = Math.sqrt(Math.pow((pointX - userX),2) + Math.pow((pointY - userY),2));
    }
}
