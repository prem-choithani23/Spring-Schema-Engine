package com.prem_choithani.class_generator;

import java.util.*;

public class Constructor {
    private List <Argument> arguments;
    private String accessModifier;
    private String content;
    private String name;

    public Constructor(List<Argument> arguments, String accessModifier, String content, String name) {
        this.arguments = arguments;
        this.accessModifier = accessModifier;
        this.content = content;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Constructor{" +
                "arguments=" + arguments +
                ", accessModifier='" + accessModifier + '\'' +
                ", content='" + content + '\'' +
                ", name='" + name + '\'' +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Constructor(List<Argument> arguments, String accessModifier, String content) {
        this.arguments = arguments;
        this.accessModifier = accessModifier;
        this.content = content;
    }

    public String getAccessModifier() {
        return accessModifier;
    }

    public void setAccessModifier(String accessModifier) {
        this.accessModifier = accessModifier;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<Argument> getArguments() {
        return arguments;
    }

    public void setArguments(List<Argument> arguments) {
        this.arguments = arguments;
    }

    public void addArgument(Argument argument) {
        this.arguments.add(argument);
    }

    public Constructor(List<Argument> arguments) {
        this.arguments = arguments;
    }

    public Constructor() {
        this.arguments = new ArrayList<>();
    }

}
