package com.prem_choithani.parser;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class Table {
    @JsonProperty("name")
    private String name;

    @JsonProperty("columns")
    private List<Column> columns;

    @JsonProperty("isJoiningTables")
    private boolean isJoiningTables = false;

    @Override
    public String toString() {
        return "Table{" +
                "name='" + name + '\'' +
                ", columns=" + columns +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Column> getColumns() {
        return columns;
    }

    public void setColumns(List<Column> columns) {
        this.columns = columns;
    }

    public Table() {
    }

    public boolean isJoiningTables() {
        return isJoiningTables;
    }

    public void setJoiningTables(boolean joiningTables) {
        isJoiningTables = joiningTables;
    }

    public Table(String name, List<Column> columns, boolean isJoiningTables) {
        this.name = name;
        this.columns = columns;
        this.isJoiningTables = isJoiningTables;
    }

    public Table(String tableName, List<Column> columns) {
        this.name = tableName;
        this.columns = columns;
    }



}
