package com.prem_choithani.parser;

public final class NamingUtils {

    public static String nameToDbName(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }

        StringBuilder result = new StringBuilder();
        char[] chars = name.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];

            // Insert underscore before uppercase letters
            if (Character.isUpperCase(c)) {

                // Avoid underscore at start
                if (i > 0) {
                    char prev = chars[i - 1];

                    // Case: "userID" -> "user_id"
                    if (Character.isLowerCase(prev) || Character.isDigit(prev)) {
                        result.append('_');
                    }

                    // Case: "HTTPServer" -> "http_server"
                    else if (Character.isUpperCase(prev)) {
                        if (i + 1 < chars.length && Character.isLowerCase(chars[i + 1])) {
                            result.append('_');
                        }
                    }
                }

                result.append(Character.toLowerCase(c));
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }

    public static String dbNameToName(String dbName) {
        if (dbName == null || dbName.isEmpty()) {
            return dbName;
        }

        StringBuilder result = new StringBuilder();
        boolean capitalizeNext = false;

        for (char c : dbName.toCharArray()) {
            if (c == '_') {
                capitalizeNext = true;
            } else {
                if (capitalizeNext) {
                    result.append(Character.toUpperCase(c));
                    capitalizeNext = false;
                } else {
                    result.append(c);
                }
            }
        }

        return result.toString();
    }

    public static String dbNameToClassName(String dbName) {
        String camel = dbNameToName(dbName);
        return camel.substring(0, 1).toUpperCase() + camel.substring(1);
    }

}
