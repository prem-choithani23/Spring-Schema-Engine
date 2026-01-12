package com.prem_choithani.file_generator;

public class Indent {

    private static final String INDENT_UNIT = "    ";

    public static String of(int level) {
        return INDENT_UNIT.repeat(Math.max(0, level));
    }
}
