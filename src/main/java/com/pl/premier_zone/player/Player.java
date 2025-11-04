package com.pl.premier_zone.player;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "player_stats")
public class Player {
    @Id //primary key
    @Column(name="name", unique=true)
    private String name;
    private String nation;
    private String pos;
    private Integer age;
    private Integer mp;
    private Double goals;
    private Double assists;
    private Double pk;
    private Double crdy;
    private Double crdr;
    private Double expgoals;
    private Double expassists;
    private String team;

    public Player() {
    }

    public Player(Double goals, String name, String nation, String pos, Integer age, Integer mp, Double assists, Double pk, Double crdy, Double crdr, Double expgoals, Double expassists, String team) {
        this.goals = goals;
        this.name = name;
        this.nation = nation;
        this.pos = pos;
        this.age = age;
        this.mp = mp;
        this.assists = assists;
        this.pk = pk;
        this.crdy = crdy;
        this.crdr = crdr;
        this.expgoals = expgoals;
        this.expassists = expassists;
        this.team = team;
    }

    public Player(String name) {
        this.name = name;
    }

    public Integer getMp() {
        return mp;
    }

    public void setMp(Integer mp) {
        this.mp = mp;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNation() {
        return nation;
    }

    public void setNation(String nation) {
        this.nation = nation;
    }

    public String getPos() {
        return pos;
    }

    public void setPos(String pos) {
        this.pos = pos;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Double getGoals() {
        return goals;
    }

    public void setGoals(Double goals) {
        this.goals = goals;
    }

    public Double getAssists() {
        return assists;
    }

    public void setAssists(Double assists) {
        this.assists = assists;
    }

    public Double getPk() {
        return pk;
    }

    public void setPk(Double pk) {
        this.pk = pk;
    }

    public Double getCrdy() {
        return crdy;
    }

    public void setCrdy(Double crdy) {
        this.crdy = crdy;
    }

    public Double getCrdr() {
        return crdr;
    }

    public void setCrdr(Double crdr) {
        this.crdr = crdr;
    }

    public Double getExpgoals() {
        return expgoals;
    }

    public void setExpgoals(Double expgoals) {
        this.expgoals = expgoals;
    }

    public Double getExpassists() {
        return expassists;
    }

    public void setExpassists(Double expassists) {
        this.expassists = expassists;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }
}
