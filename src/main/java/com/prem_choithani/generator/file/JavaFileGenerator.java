package com.prem_choithani.generator.file;

import com.prem_choithani.generator.annotation.Annotation;
import com.prem_choithani.generator.annotation.Attribute;
import com.prem_choithani.generator.clazz.*;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class JavaFileGenerator {

    public static List <Method> getAllGetters(List <Method> allMethods){
        List <Method> getters = new ArrayList<>();

        for(Method m : allMethods){
            if(m.getName().startsWith("get")){
                getters.add(m);
            }
        }

        return getters;
    }

    public static List <Method> getAllSetters(List <Method> allMethods){
        List <Method> setters = new ArrayList<>();

        for(Method m : allMethods){
            if(m.getName().startsWith("set")){
                setters.add(m);
            }
        }

        return setters;
    }

    public static List <Method> getAllAddToListMethods(List <Method> allMethods){
        List <Method> addMethods = new ArrayList<>();

        for(Method m : allMethods){
            if(m.getName().startsWith("add")){
                addMethods.add(m);
            }
        }

        return addMethods;
    }

    public static Method getToString(List <Method> allMethods){
        for(Method m : allMethods){
            if(m.getName().startsWith("toString")){
                return m;
            }
        }

        return null;
    }

    public static Constructor getNoArgConstructor(List <Constructor> allConstructors){
        for(Constructor c : allConstructors){
            if(c.getArguments().size() == 0){
                return c;
            }
        }

        return null;
    }

    public static Constructor getALlArgConstructor(List <Constructor> allConstructors){
        for(Constructor c : allConstructors){
            if(c.getArguments().size() != 0){
                return c;
            }
        }

        return null;
    }


    public static String getterText(Method getter, int indent) {

        String i = Indent.of(indent);
        String b = Indent.of(indent + 1);

        String s = "";
        s += i + "public " + getter.getReturnType() + " " + getter.getName() + "() {\n";
        s += b + getter.getContent() + "\n";
        s += i + "}\n";

        return s;
    }


    public static String setterText(Method setter, int indent) {

        Argument arg = setter.getArguments().get(0);

        String i = Indent.of(indent);
        String b = Indent.of(indent + 1);

        String s = "";
        s += i + "public " + setter.getReturnType() + " " + setter.getName() +
                "(" + arg.getType() + " " + arg.getName() + ") {\n";
        s += b + setter.getContent() + "\n";
        s += i + "}\n";

        return s;
    }


    public static boolean requiresDoubleQuotes(String annotationName){
        if(annotationName.contains("strategy") || annotationName.contains("fetch") || annotationName.contains("cascade") || annotationName.contains("orphanRemoval") || annotationName.contains("joinColumns") || annotationName.contains("inverseJoinColumns")){
            return false;
        }

        return true;
    }
    public static String fieldText(Field field, int indent) {

        String i = Indent.of(indent);
        String s = "";

        for (Annotation annotation : field.getAnnotations()) {
            s += i + annotation.getAnnotationName();

            if (!annotation.getAttributes().isEmpty()) {
                s += "(";
                List<Attribute> attributes = annotation.getAttributes();

                for (int j = 0; j < attributes.size(); j++) {
                    Attribute a = attributes.get(j);

                    if(!requiresDoubleQuotes(a.getName())){
                        s += a.getName() + " = " + a.getValue();
                    }
                    else
                    {
                        s += a.getName() + " = \"" + a.getValue() + "\"";
                    }

                    if (j < attributes.size() - 1) s += ", ";
                }
                s += ")";
            }
            s += "\n";
        }

        s += i + field.getAccessModifier() + " " +
                field.getType() + " " + field.getName() + ";";

        return s;
    }


    public static String constructorText(Constructor constructor, int indent) {

        String i = Indent.of(indent);
        String b = Indent.of(indent + 1);

        String s = "";
        s += i + constructor.getAccessModifier() + " " + constructor.getName() + "(";

        List<Argument> args = constructor.getArguments();
        for (int j = 0; j < args.size(); j++) {
            Argument a = args.get(j);
            s += a.getType() + " " + a.getName();
            if (j < args.size() - 1) s += ", ";
        }

        s += ") {\n";
        s += b + constructor.getContent() + "\n";
        s += i + "}\n";

        return s;
    }


    public static String toStringText(Method method, int indent) {

        String i = Indent.of(indent);
        String b = Indent.of(indent + 1);

        String s = "";
        s += i + method.getAnnotations().getFirst().getAnnotationName() + "\n";
        s += i + method.getAccessModifier() + " " +
                method.getReturnType() + " " + method.getName() + "() {\n";
        s += b + method.getContent() + "\n";
        s += i + "}\n";

        return s;
    }

    public static String addToListMethods(Method method, int indent) {

        String i = Indent.of(indent);
        String b = Indent.of(indent + 1);

        StringBuilder s = new StringBuilder();

        // method signature
        s.append(i)
                .append(method.getAccessModifier()).append(" ")
                .append(method.getReturnType()).append(" ")
                .append(method.getName())
                .append("(");

        Argument arg = method.getArguments().getFirst();
        s.append(arg.getType()).append(" ").append(arg.getName()).append(") {\n");

        // method body (already multi-line)
        for (String line : method.getContent().split("\n")) {
            s.append(b).append(line).append("\n");
        }

        // closing brace
        s.append(i).append("}\n");

        return s.toString();
    }



    public void prepareClassText(EntityClass entityClass , String projectRoot)
    {



//       base package statement
        Path projectRootPath = Paths.get(projectRoot);
        Path javaRoot = projectRootPath.resolve("src/main/java");

        Path basePackagePath;
        String basePackage;

        try {
            basePackagePath = detectBasePackage(javaRoot);
            basePackage = toPackageName(basePackagePath, javaRoot);
        } catch (IOException e) {
            throw new RuntimeException("Failed to detect base package", e);
        }



        List<Method> allMethods = entityClass.getMethods();

        List <Method> getters = getAllGetters(allMethods);
        List <Method> setters = getAllSetters(allMethods);
        List <Method> addMethods = getAllAddToListMethods(allMethods);
        Method toString = getToString(allMethods);

        List <Constructor> allConstructors = entityClass.getConstructors();
        Constructor noArgConstructor = getNoArgConstructor(allConstructors);
        Constructor allArgConstructor = getALlArgConstructor(allConstructors);




        String javaClassText = "";
        javaClassText += "package " + basePackage + ".entity;\n\n";

//        import statements
        javaClassText += "import jakarta.persistence.*;\n\n";
        javaClassText += "import java.util.*;\n\n";

        javaClassText += "import java.time.*;\n\n";


//        class annotations

        for(Annotation annotation : entityClass.getAnnotations()){
            javaClassText += annotation.getAnnotationName();
            if(annotation.getAttributes().size() > 0){
                javaClassText += "(";
                List <Attribute> attributes = annotation.getAttributes();

                for (int i = 0; i < attributes.size(); i++) {
                    Attribute currentAttribute = attributes.get(i);
                    if(i == attributes.size()-1){
                        javaClassText += currentAttribute.getName() + " = \"" + currentAttribute.getValue() + "\"";

                    }else
                        javaClassText += currentAttribute.getName() + " = \"" + currentAttribute.getValue() + "\"" + ",";
                }

                javaClassText += ")\n";

            }else{
                javaClassText += "\n";
            }
        }
        javaClassText += "public class " + entityClass.getClassName() + " {\n\n";

// Fields
        for (Field field : entityClass.getFields()) {
            javaClassText += fieldText(field, 1) + "\n\n";
        }

// Getters
        for (Method getter : getters) {
            javaClassText += getterText(getter, 1) + "\n";
        }

// Setters
        for (Method setter : setters) {
            javaClassText += setterText(setter, 1) + "\n";
        }

// Adder methods
        for (Method adderMethod : addMethods) {
            javaClassText += addToListMethods(adderMethod, 1) + "\n";
        }

// Constructors
        javaClassText += constructorText(noArgConstructor, 1) + "\n";
        javaClassText += constructorText(allArgConstructor, 1) + "\n";

// toString
        javaClassText += toStringText(toString, 1);

        javaClassText += "}\n";

        createClassFileAtGivenPath(entityClass , projectRoot , javaClassText);


    }

    private Path detectBasePackage(Path javaRoot) throws IOException {
        Path current = javaRoot;

        while (true) {
            List<Path> dirs = Files.list(current)
                    .filter(Files::isDirectory)
                    .toList();

            if (dirs.size() != 1) break;

            String name = dirs.getFirst().getFileName().toString();
            if (name.equalsIgnoreCase("entity")) break;

            current = dirs.getFirst();

        }
        return current;
    }

    private String toPackageName(Path basePackagePath, Path javaRoot) {
        return javaRoot.relativize(basePackagePath)
                .toString()
                .replace(File.separatorChar, '.');
    }


    public void createClassFileAtGivenPath(
            EntityClass entityClass,
            String projectRoot,
            String fileContent
    ) {

        try {
            Path projectRootPath = Paths.get(projectRoot);
            Path javaRoot = projectRootPath.resolve("src/main/java");

            Path basePackagePath = detectBasePackage(javaRoot);
            Path entityDir = basePackagePath.resolve("entity");

            Files.createDirectories(entityDir);

            Path javaFile = entityDir.resolve(entityClass.getClassName() + ".java");

            Files.writeString(
                    javaFile,
                    fileContent,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            );

        } catch (IOException e) {
            throw new RuntimeException("Failed to generate entity class", e);
        }
    }




}
