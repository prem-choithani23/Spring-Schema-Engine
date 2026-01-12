package com.prem_choithani.parser;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.*;

public class Column {

    @JsonProperty("name")
    private String name;

    @JsonProperty("type")
    private SqlType type;

    @JsonProperty("size")
    private int size;

    @JsonProperty("constraints")
    private List<SqlConstraint> constraints ;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SqlType getType() {
        return type;
    }

    public void setType(SqlType type) {
        this.type = type;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<SqlConstraint> getConstraints() {
        return constraints;
    }

    @Override
    public String toString() {
        return "Column{" +
                "name='" + name + '\'' +
                ", type=" + type +
                ", size=" + size +
                ", constraints=" + constraints +
                '}';
    }

    public void setConstraints(List<SqlConstraint> constraints) {
        this.constraints = constraints;
    }

    public Column(String name, SqlType type, int size, List<SqlConstraint> constraints) {
        this.name = name;
        this.type = type;
        this.size = size;
        this.constraints = constraints;
    }

    public Column(){
        this.constraints = new ArrayList<>();
    }
}
