package com.prem_choithani;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prem_choithani.class_generator.EntityClass;
import com.prem_choithani.class_generator.EntryPoint;
import com.prem_choithani.file_generator.JavaFileGenerator;
import com.prem_choithani.parser.Schema;
import com.prem_choithani.query_generator.AppPropertyModifier;
import com.prem_choithani.query_generator.DatabaseDetails;
import com.prem_choithani.query_generator.JdbcExecutor;
import com.prem_choithani.query_generator.QueryGenerator;

import java.io.File;
import java.io.IOException;
import java.util.*;


public class Main {
    static void main() {
//        Parse JSON & get Schema object
        ObjectMapper objectMapper = new ObjectMapper();
        File entityJson =  new File("src/main/java/com/prem_choithani/structure.json");

        String projectRoot = "/home/prem/Desktop/dlete this afterwards/test_entity_creator";
        try
        {
            Schema schema = objectMapper.readValue(entityJson, Schema.class);

//        Get classes & their attributes from it
            EntryPoint ep = new EntryPoint();
            List <EntityClass> entityClassList = ep.run(schema);

//            Generating MySQL Queries
            DatabaseDetails dbDetails = new DatabaseDetails("prem","Prem@13579","jdbc:mysql://localhost:3306/test_db");

            QueryGenerator  queryGenerator = new QueryGenerator();
            List <String> queries = queryGenerator.createTableQueries(schema);
            JdbcExecutor.executeQueries(queries , dbDetails);



//        Creating java files at base packages
            JavaFileGenerator javaFileGenerator =  new JavaFileGenerator();

            for(EntityClass entityClass : entityClassList){
                javaFileGenerator.prepareClassText(entityClass ,projectRoot);
            }

//          Modify application.properties to include data source information
            AppPropertyModifier appPropertyModifier = new AppPropertyModifier();
            appPropertyModifier.addDbDetails(dbDetails , projectRoot);

//
        }
        catch (IOException e){
            System.out.println("Exception  : " + e.getMessage());
        }



//
    }
}
