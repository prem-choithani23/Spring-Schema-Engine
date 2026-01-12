package com.prem_choithani.query_generator;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class AppPropertyModifier {

    public void addDbDetails(DatabaseDetails dbDetails , String projectRoot) {


        Path resourceDir = Paths.get(projectRoot + "/src/main/resources");
        Path applicationPropFile = Paths.get(resourceDir + "/application.properties");

        String content = "";
        content = "# Database Details" + "\n";
        content += "spring.datasource.url=" + dbDetails.getUrl() + "\n";
        content += "spring.datasource.username=" + dbDetails.getUsername()+ "\n";
        content += "spring.datasource.password=" + dbDetails.getPassword()+ "\n";
        try{
            Files.writeString(
                    applicationPropFile,
                    content,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        }catch(Exception e){
            e.printStackTrace();
        }

    }
}
