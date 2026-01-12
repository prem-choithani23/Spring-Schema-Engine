package com.prem_choithani.parser;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.*;
public class Entity {

    @JsonProperty("name")
    private String name;

    @JsonProperty("table")
    private Table table;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Table getEntityTable() {
        return table;
    }

    public void setEntityTable(Table table) {
        this.table = table;
    }

    public Entity(String name) {
        this.name = name;

    }

    public Entity() {}


    @Override
    public String toString() {
        return "Entity{" +
                "name='" + name + '\'' + "\n" +
                ", table=" + table + "\n" +
                '}' + "\n\n";
    }
}
