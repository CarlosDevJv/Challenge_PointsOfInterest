package com.carlos.gps.controller;

import com.carlos.gps.entities.POI;
import com.carlos.gps.service.POIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequestMapping(value = "/teste")
public class POIController {

    @Autowired
    private POIService poiService;

    @PostMapping(value = "/criar")
    public ResponseEntity<List<POI>> insertAll(@RequestBody List<POI> poiList){
        poiService.insertAll(poiList);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping(value = "/criar")
    public ResponseEntity<POI> insert(@RequestBody POI poi){
        poiService.insert(poi);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping(value = "/POI")
    public ResponseEntity<List<POI>> POIsProximidade(@RequestParam int x, @RequestParam int y){
        return ResponseEntity.ok().body(poiService.planoCartesianoPOI(x, y));
    }
}
