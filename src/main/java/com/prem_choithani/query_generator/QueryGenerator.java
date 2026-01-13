package com.prem_choithani.query_generator;

import com.prem_choithani.class_generator.EntityClass;
import com.prem_choithani.parser.*;

import java.util.*;

public class QueryGenerator {

    public final String DEFAULT_ID_TYPE = "BIGINT UNSIGNED";

    public static boolean hasIdField(Table table){
        List <Column> columns = table.getColumns();
        for(Column column : columns){
            if(column.getName().equals("id")){
                return true;
            }
        }

        return false;
    }

    public static boolean isPkorFk(String s){
        if(s.equalsIgnoreCase("id") || s.contains("id") || s.contains("Id"))
            return true;
        return false;
    }

    public void printAllQueries(List <String> queries){
        for(String query : queries){
            System.out.println(query);
            System.out.println("==================================");
        }
    }
    public List<String> createTableQueries(Schema schema){

        List<Entity> entities = schema.getEntities();

        List <Table> joinTables = new ArrayList<>();

        List <String> queries = new ArrayList<>();


        for(Entity entity : entities)
        {
            Table entityTable = entity.getEntityTable();

            boolean isJoinTable = !hasIdField(entityTable);
            List <String> foreignKeys = new ArrayList<>();


            String tableName = entityTable.getName();
            List<Column> columns = entityTable.getColumns();

            String query = "";

            Queue <Column> queue = new ArrayDeque<>();


            query += "CREATE TABLE IF NOT EXISTS " + tableName + " (\n";
            for(int i = 0; i < columns.size(); i++)
            {
                Column currentColumn = columns.get(i);

                String columnName = currentColumn.getName();
                String columnType  = (isPkorFk(columnName)) ? DEFAULT_ID_TYPE : currentColumn.getType().toString();
                Integer columnSize = currentColumn.getSize();



                if(columnType.equals(SqlType.VARCHAR.toString())){
                    columnType += "(" + columnSize + ")";
                }
                List < SqlConstraint> constraints = currentColumn.getConstraints();

                query += columnName + " " + columnType + " ";


                if(columnName.equalsIgnoreCase("created_at")){
                    query += SqlConstraint.DEFAULT + " CURRENT_TIMESTAMP ";
                }

                for(SqlConstraint constraint : constraints)
                {
                    String currentConstraint =  constraint.toString();

//                    if(currentConstraint.equals(SqlConstraint.PRIMARY_KEY.toString()))
//                    {
//                        query += "UNSIGNED ";
//                    }

//                    Skip FK for now will handle later using queue
                    if(currentConstraint.equals(SqlConstraint.FOREIGN_KEY.toString())){
                        foreignKeys.add(columnName);
                        queue.add(currentColumn);
                        continue;
                    }




// use AUTO_INC instead of "AUTO INC"
                    if(currentConstraint.equals(SqlConstraint.AUTO_INCREMENT.toString())){
                        query += "AUTO_INCREMENT" + " ";
                        continue;
                    }


                    query += currentConstraint + " ";
                }


                if(i != columns.size()-1 || !queue.isEmpty())
                    query += ",\n";

            }

            if(isJoinTable && !foreignKeys.isEmpty())
            {
                query += SqlConstraint.PRIMARY_KEY.toSql() + " (";
                for(int i=0; i < foreignKeys.size(); i++){
                    String currForeignKey = foreignKeys.get(i);

                    query += (i == foreignKeys.size() -1 ) ? currForeignKey : currForeignKey + " ,";

                }

                query += ") , \n";
            }


//            Foreign Key Constraint addition (using Queue)
            while(!queue.isEmpty())
            {
                Column foreignKeyColumn = queue.poll();
                String colName = foreignKeyColumn.getName();
                query += "FOREIGN KEY (" + foreignKeyColumn.getName() + ") ";

                int indexOf_id = colName.indexOf("_id");
                String referenceTableName = colName.substring(0, indexOf_id) + "s";
                query += "REFERENCES " + referenceTableName + "(" + "id)" ;

                if(!queue.isEmpty())
                    query += ",\n";

            }

            query += "\n) Engine=InnoDB;\n";

            queries.add(query);

        }

//        printAllQueries(queries);

        return queries;
    }
}
