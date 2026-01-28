package com.prem_choithani.generator.clazz;

import com.prem_choithani.generator.annotation.Annotation;

import java.util.*;

public class EntityClass {
    private String className;
    private List<Annotation> classAnnotation;
    private List <Method> methods;
    private List <Field> fields;

    public EntityClass(String className, List<Annotation> classAnnotation, List<Method> methods, List<Field> fields, List<Constructor> constructors) {
        this.className = className;
        this.classAnnotation = classAnnotation;
        this.methods = methods;
        this.fields = fields;
        this.constructors = constructors;
    }

    @Override
    public String toString() {
        return "EntityClass{\n" +
                "className='" + className + '\'' + "\n" +
                ", classAnnotation=" + classAnnotation +"\n" +
                ", methods=" + methods +"\n" +
                ", fields=" + fields +"\n" +
                ", constructors=" + constructors +"\n" +
                '}' + "\n\n\n\n\n" ;
    }

    public List<Annotation> getClassAnnotation() {
        return classAnnotation;
    }

    public void setClassAnnotation(List<Annotation> classAnnotation) {
        this.classAnnotation = classAnnotation;
    }

    public List<Constructor> getConstructors() {
        return constructors;
    }

    public void setConstructors(List<Constructor> constructors) {
        this.constructors = constructors;
    }

    private List <Constructor> constructors;

    public EntityClass() {
        methods = new ArrayList<>();
        fields = new ArrayList<>();
        classAnnotation = new ArrayList<>();
        constructors = new ArrayList<>();
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public List<Annotation> getAnnotations() {
        return classAnnotation;
    }

    public void setAnnotation(List<Annotation> classAnnotation) {
        this.classAnnotation = classAnnotation;
    }

    public List<Method> getMethods() {
        return methods;
    }

    public void setMethods(List<Method> methods) {
        this.methods = methods;
    }

    public List<Field> getFields() {
        return fields;
    }

    public void setFields(List<Field> fields) {
        this.fields = fields;
    }


    public void addAnnotation(Annotation annotation){
        classAnnotation.add(annotation);
    }
    public void addMethod(Method method){
        methods.add(method);
    }
    public void addField(Field field){
        fields.add(field);
    }

    public void addConstructor(Constructor constructor){
        constructors.add(constructor);
    }

}
