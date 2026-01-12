package com.prem_choithani.query_generator;

public class DatabaseDetails {
    private String username;
    private String password;
    private String url;

    public DatabaseDetails(String username, String password, String url) {
        this.username = username;
        this.password = password;
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public DatabaseDetails(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public DatabaseDetails() {
    }

    @Override
    public String  toString() {
        return "DatabaseDetails{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
