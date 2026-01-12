package com.prem_choithani.class_generator;

import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.prem_choithani.annotation.Annotation;
import com.prem_choithani.annotation.AnnotationName;
import com.prem_choithani.annotation.Attribute;
import com.prem_choithani.file_generator.Indent;
import com.prem_choithani.parser.*;

import java.util.*;
import java.util.concurrent.locks.ReentrantLock;


public class EntryPoint {


    static List <ReverseMapper> oneToManyRemaining = new ArrayList<>();
    static List <ReverseMapper> oneToOneRemaining = new ArrayList<>();
    static List <ReverseMapper> manyToManyRemaining = new ArrayList<>();

    public Method getGetterMethodOfField(Field field){


        String fieldName = field.getName();

        String methodName = "get" + fieldName.substring(0,1).toUpperCase() + fieldName.substring(1);
        String accessModifier = "public";
        String returnType = field.getType();
        String content = "return" + " " + "this." + fieldName + ";";


        Method getterMethod = new Method();
        getterMethod.setName(methodName);
        getterMethod.setAccessModifier(accessModifier);
        getterMethod.setReturnType(returnType);
        getterMethod.setContent(content);

        return getterMethod;
    }

    public Method getSetterMethodOfField(Field field){

        Method setterMethod = new Method();

        String fieldName = field.getName();

        String methodName = "set" + fieldName.substring(0,1).toUpperCase() + fieldName.substring(1);
        String accessModifier = "public";
        String returnType = "void";
        String content = "this." + fieldName + " = " + fieldName + ";";
        Argument argument = new Argument(fieldName ,field.getType());


        setterMethod.setName(methodName);
        setterMethod.setAccessModifier(accessModifier);
        setterMethod.setReturnType(returnType);
        setterMethod.addArgument(argument);
        setterMethod.setContent(content);


        return setterMethod;
    }

    public List <Annotation> getEntityClassAnnotations(String name){

//        @Entity annotation
        Annotation entityAnnotation = new Annotation(AnnotationName.ENTITY.toString()  , new ArrayList<>());

        //        @Table(name  = "") annotation
        List<Attribute> tableAttributes = new ArrayList<>();
        tableAttributes.add(new Attribute("name", name));
        Annotation tableAnnotation = new Annotation(AnnotationName.TABLE.toString()  ,tableAttributes);


        return List.of(entityAnnotation, tableAnnotation);
    }

    public Annotation getColumnFieldAnnotation(String name){

        List<Attribute> columnAttributes = new ArrayList<>();
        columnAttributes.add(new Attribute("name", name));
        Annotation columnAnnotation = new Annotation(AnnotationName.COLUMN.toString()  , columnAttributes);

        return columnAnnotation;
    }

    public List<Annotation> getIdFieldAnnotation(){

        Annotation idAnnotation = new Annotation(AnnotationName.ID.toString()  , new ArrayList<>());

        List<Attribute> generatedValueAttributes = new ArrayList<>();
        generatedValueAttributes.add(new Attribute("strategy", "GenerationType.IDENTITY"));
        Annotation generatedValueAnnotation = new Annotation(AnnotationName.GENERATED_VALUE.toString()  , generatedValueAttributes);

        return List.of(idAnnotation, generatedValueAnnotation);
    }

    public static Method generateToString(String className, List<Field> fields) {

        Method toStringMethod = new Method();
        toStringMethod.setName("toString");
        toStringMethod.setAccessModifier("public");
        toStringMethod.setReturnType("String");
        toStringMethod.addAnnotation(
                new Annotation(AnnotationName.OVERRIDE.toString(), new ArrayList<>())
        );

        StringBuilder body = new StringBuilder();

        body.append("return \"")
                .append(className)
                .append("{\" +\n");

        for (int i = 0; i < fields.size(); i++) {

            Field field = fields.get(i);
            String fieldName = field.getName();
            String fieldType = field.getType();

            body.append("       \"")
                    .append(fieldName)
                    .append("=");

            // Open quote for String fields
            if ("String".equals(fieldType)) {
                body.append("'");
            }

            body.append("\" + ")
                    .append(fieldName);

            // Close quote for String fields
            if ("String".equals(fieldType)) {
                body.append(" + \"'\"");
            }

            if (i < fields.size() - 1) {
                body.append(" + \", \" +\n");
            } else {
                body.append(" +\n");
            }
        }

        body.append("       \"}\";");

        toStringMethod.setContent(body.toString());

        return toStringMethod;
    }

    private static Method getAddMethod(String parentClass, Field field) {

        Method addMethod = new Method();
        addMethod.setName("add" + parentClass);
        addMethod.setReturnType("void");
        addMethod.setAccessModifier("public");

        Argument arg = new Argument(
                parentClass.substring(0,1).toLowerCase() + parentClass.substring(1),
                parentClass
        );
        addMethod.addArgument(arg);

        String methodContent = "";
        methodContent += "if (" + field.getName() + " == null) {\n";
        methodContent += Indent.of(2) + field.getName() + " = new ArrayList<>();\n";
        methodContent += "}\n";
        methodContent += field.getName() + ".add(" + arg.getName() + ");";

        addMethod.setContent(methodContent);

        return addMethod;
    }

    public Field getFieldFromColumn(Column column , String className) {
        Field field = new Field();

        List <SqlConstraint> constraints = column.getConstraints();

//        If constraint is foreign key
        if(constraints.contains(SqlConstraint.FOREIGN_KEY))
        {

            int indexOf_id = column.getName().indexOf("_id");
            String fieldName = NamingUtils.dbNameToName(column.getName().substring(0 , indexOf_id));
            String fieldType = NamingUtils.dbNameToClassName(fieldName);
            String accessModifier = "private";

//                if foreign + UNIQUE ---> 1-1

            if(constraints.contains(SqlConstraint.UNIQUE)){
//                OneToOne
                Annotation oneToOne = new Annotation(AnnotationName.ONE_TO_ONE.toString() , new ArrayList<>());
                oneToOne.addAttribute(new Attribute("orphanRemoval" , "true"));
                oneToOne.addAttribute(new Attribute("fetch" , "FetchType.LAZY"));
                oneToOne.addAttribute(new Attribute("cascade" , "CascadeType.ALL"));

                Annotation joinColumn = new Annotation(AnnotationName.JOIN_COLUMN.toString() , new ArrayList<>());
                joinColumn.addAttribute(new Attribute("name" , column.getName()));

                field.addAnnotation(oneToOne);
                field.addAnnotation(joinColumn);
                field.setName(fieldName);
                field.setType(fieldType);
                field.setAccessModifier(accessModifier);


                ReverseMapper reverseMapper = new ReverseMapper(className ,fieldType);
                oneToOneRemaining.add(reverseMapper);

                return field;

            }
            else
            {
//                If foreign Only but NOT UNIQUE then ManyToOne
//              Many to one
                Annotation manyToOne = new Annotation(AnnotationName.MANY_TO_ONE.toString() , new ArrayList<>());
                manyToOne.addAttribute(new Attribute("fetch" , "FetchType.LAZY"));

                Annotation joinColumn = new Annotation(AnnotationName.JOIN_COLUMN.toString() , new ArrayList<>());
                joinColumn.addAttribute(new Attribute("name" , column.getName()));

                field.addAnnotation(manyToOne);
                field.addAnnotation(joinColumn);
                field.setName(fieldName);
                field.setType(fieldType);
                field.setAccessModifier(accessModifier);


//    This is for BIDRECTIONAL PURPOSES
                ReverseMapper reverseMapper = new ReverseMapper(className ,fieldType);
                oneToManyRemaining.add(reverseMapper);

                return field;
//
            }

        }


        String fieldName = NamingUtils.dbNameToName(column.getName());
        String fieldType = SqlTypeMapper.toJavaType(column.getType());

        field.setAccessModifier("private");

        if (column.getName().equalsIgnoreCase("id")) {
            field.setName("id");
            for (Annotation annotation : getIdFieldAnnotation()) {
                field.addAnnotation(annotation);
            }
        } else {

            field.setName(fieldName);
        }

        field.setType(fieldType);
        field.addAnnotation(getColumnFieldAnnotation(column.getName()));

        return field;
    }

    public Constructor getEmptyConstructor(String className){
        Constructor emptyConstructor = new Constructor();
        emptyConstructor.setName(className);
        emptyConstructor.setAccessModifier("public");
        emptyConstructor.setContent("");



        return emptyConstructor;
    }

    public Constructor getAllArgumentConstructor(String className , List<Field> fields){
        Constructor allArgumentConstructor = new Constructor();
        allArgumentConstructor.setName(className);
        allArgumentConstructor.setAccessModifier("public");

        String contentString  = "";

        for(Field field : fields) {
            if(field.getName().equalsIgnoreCase("id")) continue;
            contentString += "    " + "this." + field.getName() + " =  " +  field.getName() + ";\n";
            allArgumentConstructor.addArgument(new Argument(field.getName() , field.getType()));
        }

        allArgumentConstructor.setContent(contentString);

        return  allArgumentConstructor;
    }

    public void handleOneToOne(EntityClass entityClass , String parentClass  )
    {
        Field field = new Field();
        field.setType(parentClass);
        field.setName(parentClass.substring(0,1).toLowerCase() + parentClass.substring(1));
        field.setAccessModifier("private");


        Annotation oneToOne = new Annotation(AnnotationName.ONE_TO_ONE.toString() , new ArrayList<>());
        oneToOne.addAttribute(new Attribute("mappedBy" , entityClass.getClassName().substring(0,1).toLowerCase() + entityClass.getClassName().substring(1)));
        oneToOne.addAttribute(new Attribute("cascade" , "{CascadeType.DETACH , CascadeType.MERGE , CascadeType.PERSIST , CascadeType.REFRESH}"));


        field.addAnnotation(oneToOne);
        entityClass.addField(field);

        Method getter = getGetterMethodOfField(field);
        Method setter = getSetterMethodOfField(field);

//        add getter & setter
        entityClass.addMethod(getter);
        entityClass.addMethod(setter);
    }

    public void handleOneToMany(EntityClass entityClass , String parentClass )
    {
        Field field = new Field();
        field.setType("List <" + parentClass + ">");
        String plural = parentClass + "s";
        field.setName(
                plural.substring(0,1).toLowerCase() + plural.substring(1)
        );
        field.setAccessModifier("public");


        Annotation oneToMany = new Annotation(AnnotationName.ONE_TO_MANY.toString() , new ArrayList<>());
        oneToMany.addAttribute(new Attribute("mappedBy" , entityClass.getClassName().substring(0,1).toLowerCase() + entityClass.getClassName().substring(1)));
        oneToMany.addAttribute(new Attribute("cascade"  , "{CascadeType.DETACH , CascadeType.PERSIST , CascadeType.REFRESH ,CascadeType.MERGE}"));

        field.addAnnotation(oneToMany);
        entityClass.addField(field);

        Method getter = getGetterMethodOfField(field);
        Method setter = getSetterMethodOfField(field);

//        add getter & setter
        entityClass.addMethod(getter);
        entityClass.addMethod(setter);

//        add method for list
        Method addMethod = getAddMethod(parentClass, field);

        entityClass.addMethod(addMethod);

    }

    public void handleManyToMany(EntityClass class1 , EntityClass class2, List<Entity> entities ){
        String class1Name = class1.getClassName();
        String class2Name = class2.getClassName();

        String tableName = class1Name.toLowerCase() + "_" +  class2Name.toLowerCase();

        Table table = null;
        for(Entity entity : entities){
            Table tempTable = entity.getEntityTable();
            if(tempTable.getName().equalsIgnoreCase(tableName)){
                table = tempTable;
                break;
            }
        }
        List <Column> columns = table.getColumns();

        EntityClass ownerClass = class1;
        for(Column column : columns){
            if(column.getConstraints().contains(SqlConstraint.FOREIGN_KEY)){
                if(column.getName().contains(class2.getClassName().toLowerCase())){
                    ownerClass = class2;
                    break;
                }
            }
        }
        EntityClass childClass = ownerClass == class1 ? class2 : class1;



//        Annotation & Field for Owner class
        Field ownerField = new Field();
        ownerField.setName(childClass.getClassName().substring(0,1).toLowerCase() + childClass.getClassName().substring(1) + "s");
        ownerField.setAccessModifier("private");
        ownerField.setType("List <" + childClass.getClassName() + ">");

        Annotation manyToManyOwner = new Annotation(AnnotationName.MANY_TO_MANY.toString() , new ArrayList<>());
        manyToManyOwner.addAttribute(new Attribute("fetch" ,"FetchType.LAZY"));
        manyToManyOwner.addAttribute(new Attribute("cascade" ,"{CascadeType.PERSIST, CascadeType.MERGE ,  CascadeType.REFRESH , CascadeType.DETACH}"));

        Annotation joinTable = new  Annotation(AnnotationName.JOIN_TABLE.toString() , new ArrayList<>());
        joinTable.addAttribute(new Attribute("name" , tableName));
        joinTable.addAttribute(new Attribute("joinColumns" ,
                AnnotationName.JOIN_COLUMN.toString() + "(name = \"" + ownerClass.getClassName().toLowerCase()+"_id\")" ));
        joinTable.addAttribute(new Attribute("inverseJoinColumns" ,
                AnnotationName.JOIN_COLUMN.toString() + "(name = \"" + childClass.getClassName().toLowerCase()+"_id\")" ));

        ownerField.addAnnotation(manyToManyOwner);
        ownerField.addAnnotation(joinTable);





//      Annotation & Field for Child class
        Field childField = new Field();
        childField.setName(ownerClass.getClassName().substring(0,1).toLowerCase() + ownerClass.getClassName().substring(1) + "s");
        childField.setAccessModifier("private");
        childField.setType("List <" + ownerClass.getClassName() + ">");

        Annotation manyToManyChild = new Annotation(AnnotationName.MANY_TO_MANY.toString() , new ArrayList<>());
        manyToManyChild.addAttribute(new Attribute("mappedBy" , ownerField.getName()));
        manyToManyChild.addAttribute(new Attribute("fetch" ,"FetchType.LAZY"));
        manyToManyChild.addAttribute(new Attribute("cascade" ,"{CascadeType.PERSIST, CascadeType.MERGE ,  CascadeType.REFRESH , CascadeType.DETACH}"));

        childField.addAnnotation(manyToManyChild);


//        Add adder methods & fields to child
        Method adderChild  = getAddMethod( ownerClass.getClassName(),childField);
        childClass.addField(childField);
        childClass.addMethod(adderChild);

//        Add adder methods & fields to owner
        Method adderOwner  = getAddMethod( childClass.getClassName(),ownerField);
        ownerClass.addField(ownerField);
        ownerClass.addMethod(adderOwner);

//        getter & setter & all arg constructor for the new field (owner)
        Method getterOwner = getGetterMethodOfField(ownerField);
        Method setterOwner = getSetterMethodOfField(ownerField);
        ownerClass.addMethod(getterOwner);
        ownerClass.addMethod(setterOwner);
        Constructor allArgOwner = getAllArgumentConstructor(ownerClass.getClassName(), ownerClass.getFields());
        ownerClass.addConstructor(allArgOwner);


//        getter & setter & all arg constructor for the new field (child)
        Method getterChild = getGetterMethodOfField(childField);
        Method setterChild = getSetterMethodOfField(childField);
        childClass.addMethod(getterChild);
        childClass.addMethod(setterChild);
        Constructor allArgChild = getAllArgumentConstructor(childClass.getClassName(), childClass.getFields());
        ownerClass.addConstructor(allArgChild);

    }



    public List<EntityClass> run(Schema schema) {

//        GET ALL ENTITIES
        List<Entity> entities = schema.getEntities();
//        DEFINE NUM OF ENTITIES
        final int NUM_ENTITIES = entities.size();

//        DEFINE A LIST OF CLASSES WE GONNA MAKE
        List<EntityClass> entityClasses = new ArrayList<>();


        for(Entity entity : entities)
        {


//           Create a entity class
           EntityClass entityClass = new EntityClass();

//           get its table
           Table entityTable = entity.getEntityTable();



//           set the name of the class , by converting dbName to Name
           entityClass.setClassName(entity.getName());

//           Start working on CLASS annotations ( @Entity , @Table(name = table_name) are must)
           List <Annotation> classAnnotations = getEntityClassAnnotations(entityTable.getName());
           entityClass.setAnnotation(classAnnotations);

           if(entityTable.isJoiningTables()){

               String class1 = entityTable.getName().split("_")[0];
               String class2 = entityTable.getName().split("_")[1];

               class1 = NamingUtils.dbNameToClassName(class1);
               class2 = NamingUtils.dbNameToClassName(class2);

               System.out.println(class1);
               System.out.println(class2);

               ReverseMapper rm = new ReverseMapper(class1, class2);
               manyToManyRemaining.add(rm);
               continue;
           }


//          Get all the column names which are soon going to become fields
           List <Column> tableColumns = entityTable.getColumns();

//           Define number of fields for this class
           final int NUMBER_OF_FIELDS = tableColumns.size();

//           Start working on fields

//            1. Id field by default



            for(Column column : tableColumns)
            {

                Field field = getFieldFromColumn(column , entityClass.getClassName());
//                Add This Field to the entityclass created
                entityClass.addField(field);
            }




//           Start working on methods
//            1. Getters & Setters

           for(Field field : entityClass.getFields()) {


               Method getterMethod = getGetterMethodOfField(field);
               entityClass.addMethod(getterMethod);

               Method setterMethod = getSetterMethodOfField(field);
               entityClass.addMethod(setterMethod);
           }

//            2. toString()

//
            Method toStringMethod = generateToString(entityClass.getClassName(), entityClass.getFields());
            entityClass.addMethod(toStringMethod);


//          Start working on Constructors
//            1. Empty Constructor


            Constructor emptyConstructor = getEmptyConstructor(entityClass.getClassName());
            Constructor allArgumentConstructor = getAllArgumentConstructor(entityClass.getClassName(), entityClass.getFields());

//            2. All Argument Constructor
            entityClass.addConstructor(allArgumentConstructor);
            entityClass.addConstructor(emptyConstructor);



            entityClasses.add(entityClass);

        }

//        AFTER ALL CLASSES ARE DONE EVALUATING THERE MIGHT STILL BE SOME CLASSES WHICH ARE LEFT TO DO BIDIRECTINAL MAPPING
//        Some are pointing by M-1  , the other way around that is 1-M is not there , so we wanna add it
//        also , 1-1 is 1 side , we wanna map it to 2 side

//        For remaining 1-1
        for(EntityClass entityClass : entityClasses) {

            for(ReverseMapper rm : oneToOneRemaining){
                String doneClass = rm.getDoneClass();
                String remainingClass = rm.getRemainingClass();

                if(entityClass.getClassName().equals(remainingClass))
                {
                    handleOneToOne(entityClass , doneClass);
                }
            }

        }
//        For remaining 1-M
        for(EntityClass entityClass : entityClasses) {

            for(ReverseMapper rm : oneToManyRemaining){
                String doneClass = rm.getDoneClass();
                String remainingClass = rm.getRemainingClass();

                if(entityClass.getClassName().equals(remainingClass))
                {
                    handleOneToMany(entityClass , doneClass);
                }
            }

        }
//        For M-M
        Map<String, EntityClass> entityMap = new HashMap<>();

        for (EntityClass ec : entityClasses) {
            entityMap.put(ec.getClassName(), ec);
        }

        for (ReverseMapper rm : manyToManyRemaining) {

            EntityClass class1 = entityMap.get(rm.getDoneClass());
            EntityClass class2 = entityMap.get(rm.getRemainingClass());

            if (class1 != null && class2 != null) {
                handleManyToMany(class1, class2 , entities);
            }
        }


        return entityClasses;



    }
}
