package com.tian.tianjava.entity;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

import java.time.LocalTime;
import java.util.Date;

@Setter
@Getter
public class Exportdate {
    private Integer id;
    private LocalDate day;
    private LocalTime time;
    private String name;
    private Date date;

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Exportdate(Integer id, LocalDate day, LocalTime time) {
        this.id = id;
        this.day = day;
        this.time = time;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDay() {
        return day;
    }

    public void setDay(LocalDate day) {
        this.day = day;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }
}
