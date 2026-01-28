package com.prem_choithani.generator.clazz;

import com.prem_choithani.generator.annotation.Annotation;


import java.util.ArrayList;
import java.util.List;

public class Method {
    private String name;
    private String returnType;
    private String accessModifier = "public";
    private String content;
    private List<Argument> arguments;
    private Field associatedField;

    public void setAssociatedField(Field field) {
        this.associatedField = field;
    }

    public Field getAssociatedField() {
        return associatedField;
    }


    @Override
    public String toString() {
        return "Method{" +
                "name='" + name + '\'' +
                ", returnType='" + returnType + '\'' +
                ", accessModifier='" + accessModifier + '\'' +
                ", content='" + content + '\'' +
                ", arguments=" + arguments +
                ", annotations=" + annotations +
                '}';
    }

    private List<Annotation> annotations;



    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Method(String name, String returnType, String accessModifier, String content, List<Argument> arguments, List<Annotation> annotations) {
        this.name = name;
        this.returnType = returnType;
        this.accessModifier = accessModifier;
        this.content = content;
        this.arguments = arguments;
        this.annotations = annotations;
    }

    public Method(String name, String returnType, String accessModifier, List<Argument> arguments, List<Annotation> annotations) {
        this.name = name;
        this.returnType = returnType;
        this.accessModifier = accessModifier;
        this.arguments = arguments;
        this.annotations = annotations;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReturnType() {
        return returnType;
    }

    public void setReturnType(String returnType) {
        this.returnType = returnType;
    }

    public String getAccessModifier() {
        return accessModifier;
    }

    public void setAccessModifier(String accessModifier) {
        this.accessModifier = accessModifier;
    }

    public List<Argument> getArguments() {
        return arguments;
    }

    public void setArguments(List<Argument> arguments) {
        this.arguments = arguments;
    }

    public List<Annotation> getAnnotations() {
        return annotations;
    }

    public void setAnnotations(List<Annotation> annotations) {
        this.annotations = annotations;
    }

    public Method() {
        arguments = new ArrayList<>();
        annotations = new ArrayList<>();
    }

    public  void addArgument(Argument argument){
        arguments.add(argument);
    }

    public  void addAnnotation(Annotation annotation){
        annotations.add(annotation);
    }


}
