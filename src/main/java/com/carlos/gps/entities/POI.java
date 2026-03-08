package com.carlos.gps.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.io.Serializable;

@Entity
public class POI implements Serializable {
    private static final long SerialVersionUID = 1L;

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;
    private String name;
    private Integer coordinateX;
    private Integer coordinateY;

    public POI() {
    }

    public POI(Integer id, String name, Integer coordinateX, Integer coordinateY) {
        this.id = id;
        this.name = name;
        if (coordinateX >= 0){
            this.coordinateX = coordinateX;}
        if (coordinateY >= 0){
            this.coordinateY = coordinateY;
        }
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCoordinateX() {
        return coordinateX;
    }

    public void setCoordinateX(Integer coordinateX) {
        this.coordinateX = coordinateX;
    }

    public Integer getCoordinateY() {
        return coordinateY;
    }

    public void setCoordinateY(Integer coordinateY) {
        this.coordinateY = coordinateY;
    }
}
