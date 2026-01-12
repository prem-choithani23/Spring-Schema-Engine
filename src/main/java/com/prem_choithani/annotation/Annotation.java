package com.prem_choithani.annotation;

import java.util.HashMap;
import java.util.Map;
import java.util.*;

public class Annotation {
    String annotationName;
    List <Attribute> attributes;

    public Annotation(String annotationName) {
        this.annotationName = annotationName;
        this.attributes = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Annotation{" +
                "annotationName='" + annotationName + '\'' +
                ", attributes=" + attributes +
                '}';
    }

    public Annotation(String annotationName, List<Attribute> attributes) {
        this.annotationName = annotationName;
        this.attributes = attributes;
    }

    public Annotation() {
        this.attributes = new LinkedList<>();
    }

    public List<Attribute> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<Attribute> attributes) {
        this.attributes = attributes;
    }

    public String getAnnotationName() {
        return annotationName;
    }

    public void addAttribute(Attribute attribute){
        this.attributes.add(attribute);
    }

    public void setAnnotationName(String annotationName) {
        this.annotationName = annotationName;
    }

}
