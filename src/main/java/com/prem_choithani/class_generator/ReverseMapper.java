package com.prem_choithani.class_generator;

public class ReverseMapper {
    private String doneClass;
    private String remainingClass;

    @Override
    public String toString() {
        return "ReverseMapper{" +
                "doneClass='" + doneClass + '\'' +
                ", remainingClass='" + remainingClass + '\'' +
                '}';
    }

    public ReverseMapper(String doneClass, String remainingClass) {
        this.doneClass = doneClass;
        this.remainingClass = remainingClass;
    }

    public ReverseMapper() {
    }

    public String getDoneClass() {
        return doneClass;
    }

    public void setDoneClass(String doneClass) {
        this.doneClass = doneClass;
    }

    public String getRemainingClass() {
        return remainingClass;
    }

    public void setRemainingClass(String remainingClass) {
        this.remainingClass = remainingClass;
    }
}
