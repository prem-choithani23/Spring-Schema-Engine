package com.prem_choithani.generator.file;

public class Indent {

    private static final String INDENT_UNIT = "    ";

    public static String of(int level) {
        return INDENT_UNIT.repeat(Math.max(0, level));
    }
}
