package com.prem_choithani.parser;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.*;

public class Schema {

    @JsonProperty("entities")
    private List<Entity> entities;

    public Schema(List<Entity> entities) {
        this.entities = entities;
    }

    @Override
    public String toString() {
        return "Schema{" +
                "entities=" + entities +
                '}';
    }

    public Schema() {
    }

    public List<Entity> getEntities() {
        return entities;
    }

    public void setEntities(List<Entity> entities) {
        this.entities = entities;
    }
}
