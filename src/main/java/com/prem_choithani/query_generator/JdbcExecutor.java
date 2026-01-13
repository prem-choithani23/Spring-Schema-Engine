package com.prem_choithani.query_generator;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

public class JdbcExecutor {

    public static void executeQueries(List<String> queries , DatabaseDetails databaseDetails) {


//        Form the connection
        try(
            Connection connection = DriverManager.getConnection(
                    databaseDetails.getUrl(),
                    databaseDetails.getUsername(),
                    databaseDetails.getPassword()
            );
            Statement statement = connection.createStatement();
        )
        {
            // Transaction-safe schema creation
            connection.setAutoCommit(false);

            // Disable FK checks (VERY important)
            statement.execute("SET FOREIGN_KEY_CHECKS = 0;");

            for (String query : queries) {
                System.out.println("Executing:\n" + query);
                statement.execute(query);
            }

            statement.execute("SET FOREIGN_KEY_CHECKS = 1;");
            connection.commit();

            System.out.println("All tables created successfully ✅✅✅");
        }

        catch (SQLException e){
            e.printStackTrace();
        }
    }
}