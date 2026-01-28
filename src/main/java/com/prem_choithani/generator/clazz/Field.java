package com.prem_choithani.generator.clazz;

import java.util.ArrayList;
import java.util.List;
import com.prem_choithani.generator.annotation.Annotation;

public class Field {
    private String name;
    private String type;

    @Override
    public String toString() {
        return "Field{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", accessModifier='" + accessModifier + '\'' +
                ", annotations=" + annotations +
                '}';
    }

    private String accessModifier = "private";
    private List<Annotation> annotations;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAccessModifier() {
        return accessModifier;
    }

    public void setAccessModifier(String accessModifier) {
        this.accessModifier = accessModifier;
    }

    public List<Annotation> getAnnotations() {
        return annotations;
    }

    public void setAnnotations(List<Annotation> annotations) {
        this.annotations = annotations;
    }

    public Field(String name, String returnType, String accessModifier, List<Annotation> annotations) {
        this.name = name;
        this.type = returnType;
        this.accessModifier = accessModifier;
        this.annotations = annotations;
    }

    public Field() {
        annotations = new ArrayList<>();
    }

    public void addAnnotation(Annotation annotation){
        annotations.add(annotation);
    }
}
