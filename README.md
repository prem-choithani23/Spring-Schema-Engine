# Spring Schema Engine

Spring Schema Engine is a **schema-driven Java code and SQL generation tool** that converts a JSON-based database schema into:

1. **Java Entity classes** with database mappings and relationships
2. **Executable SQL queries** for creating the corresponding database tables

The project uses a single JSON file as the **source of truth** for the application's entities, tables, columns, constraints, and relationships.

Instead of manually writing entity classes and SQL table definitions, developers define the database structure once in JSON and let the engine generate the required application and database artifacts.

---

## Overview

In a typical Spring backend, the same database structure often has to be represented in multiple places:

```text
Java Entity Classes
        │
        ├── Fields
        ├── Table Names
        ├── Constraints
        └── Relationships
                │
                ▼
          Database Schema
                │
                ├── Tables
                ├── Columns
                ├── Constraints
                └── Foreign Keys
```

Maintaining these definitions manually can become repetitive and error-prone as the application grows.

Spring Schema Engine introduces a **schema-first approach**:

```text
                Entity JSON
                    │
                    ▼
          ┌───────────────────┐
          │ Spring Schema      │
          │ Engine             │
          └─────────┬─────────┘
                    │
             ┌──────┴──────┐
             │             │
             ▼             ▼
      Class Generator   Query Generator
             │             │
             ▼             ▼
       Java Entities     SQL Queries
             │             │
             ▼             ▼
        entity/ folder    JDBC
                           │
                           ▼
                       Database
```

The JSON schema therefore acts as the **single source of truth**.

---

# Features

* JSON-based entity and database schema definition
* Automatic Java entity class generation
* Automatic SQL query generation
* Field and table metadata generation
* SQL constraint handling
* Primary key generation
* Auto-increment support
* `NOT NULL` constraint support
* `UNIQUE` constraint support
* Foreign key handling
* Automatic relationship inference
* One-to-One relationship support
* One-to-Many relationship support
* Many-to-One relationship support
* Many-to-Many relationship support through joining tables
* JDBC-based SQL execution
* Automatic database table creation
* Automatic generation of the `entity/` directory
* Schema metadata used as the source for both Java and SQL generation

---

# Input

The engine takes two primary inputs:

```text
1. Entity JSON schema
2. Project root
```

The JSON describes the database structure, while the project root tells the class generator where the generated Java entity files should be placed.

---

# JSON Schema

The schema follows an entity → table → columns structure.

A complete example:

```json
{
  "entities": [
    {
      "name": "Student",
      "table": {
        "name": "students",
        "columns": [
          {
            "name": "id",
            "type": "BIGINT",
            "constraints": [
              "PRIMARY KEY",
              "AUTO INCREMENT"
            ]
          },
          {
            "name": "email",
            "type": "VARCHAR",
            "size": 320,
            "constraints": [
              "NOT NULL",
              "UNIQUE"
            ]
          },
          {
            "name": "created_at",
            "type": "TIMESTAMP",
            "constraints": [
              "NOT NULL"
            ]
          }
        ]
      }
    }
  ]
}
```

---

# Schema Structure

Each entity contains two major components:

```text
Entity
 ├── name
 └── table
      ├── name
      └── columns[]
```

Each column contains:

```text
Column
 ├── name
 ├── type
 ├── size (optional)
 └── constraints (optional)
```

---

## Entity

The `name` represents the Java entity name.

```json
{
  "name": "Student"
}
```

This can result in:

```text
Student.java
```

---

## Table

The `table.name` specifies the corresponding relational database table.

```json
{
  "table": {
    "name": "students"
  }
}
```

The generated entity is therefore associated with:

```text
Student → students
```

---

## Columns

Each column describes a database column.

For example:

```json
{
  "name": "email",
  "type": "VARCHAR",
  "size": 320,
  "constraints": [
    "NOT NULL",
    "UNIQUE"
  ]
}
```

This provides the generator with information about:

* Column name
* SQL type
* Size
* Constraints

---

# Supported Constraints

The schema supports constraint metadata such as:

### Primary Key

```json
"constraints": ["PRIMARY KEY"]
```

### Auto Increment

```json
"constraints": ["AUTO INCREMENT"]
```

### Not Null

```json
"constraints": ["NOT NULL"]
```

### Unique

```json
"constraints": ["UNIQUE"]
```

### Foreign Key

```json
"constraints": ["FOREIGN KEY"]
```

Multiple constraints can be applied to the same column:

```json
"constraints": [
  "NOT NULL",
  "FOREIGN KEY",
  "UNIQUE"
]
```

This allows the JSON schema to represent common relational database constraints without writing SQL directly.

---

# Class Generator

The **Class Generator** converts the JSON schema into Java entity classes.

Its input is:

```text
Entity JSON + Project Root
```

Its output is:

```text
<Project Root>
└── entity/
    ├── Student.java
    ├── StudentProfile.java
    ├── Department.java
    ├── Instructor.java
    ├── Course.java
    ├── Assignment.java
    ├── Exam.java
    └── ...
```

The generated classes contain the fields and database relationship mappings derived from the schema.

---

# Relationship Generation

One of the main features of the project is the ability to derive entity relationships from the schema.

Relationships are inferred using:

* Foreign-key columns
* Column uniqueness
* Entity structure
* Joining tables

The schema does not need to explicitly declare:

```text
@OneToMany
@ManyToOne
@ManyToMany
```

Instead, the engine derives the relationship from the database structure.

---

## One-to-One

Consider:

```json
{
  "name": "StudentProfile",
  "table": {
    "name": "student_profiles",
    "columns": [
      {
        "name": "student_id",
        "type": "BIGINT",
        "constraints": [
          "NOT NULL",
          "FOREIGN KEY",
          "UNIQUE"
        ]
      }
    ]
  }
}
```

The important part is:

```text
FOREIGN KEY + UNIQUE
```

A foreign key that is also unique means that multiple profiles cannot reference the same student.

This allows the relationship to be interpreted as:

```text
Student 1 ───────── 1 StudentProfile
```

---

# One-to-Many / Many-to-One

Consider:

```json
{
  "name": "Course",
  "table": {
    "name": "courses",
    "columns": [
      {
        "name": "department_id",
        "type": "INT",
        "constraints": [
          "NOT NULL",
          "FOREIGN KEY"
        ]
      }
    ]
  }
}
```

The foreign key:

```text
courses.department_id
        ↓
departments.id
```

represents:

```text
Department 1 ─────────< Course
```

From the entity perspective:

```text
Department → One-to-Many → Course
Course     → Many-to-One → Department
```

The engine generates the corresponding relationship mappings in the Java entities.

---

# Many-to-Many

Many-to-many relationships are represented using a **joining table**.

For example:

```json
{
  "name": "Enrollment",
  "table": {
    "isJoiningTables": true,
    "name": "course_student",
    "columns": [
      {
        "name": "student_id",
        "type": "BIGINT",
        "constraints": [
          "NOT NULL",
          "FOREIGN KEY"
        ]
      },
      {
        "name": "course_id",
        "type": "BIGINT",
        "constraints": [
          "NOT NULL",
          "FOREIGN KEY"
        ]
      }
    ]
  }
}
```

The important property is:

```json
"isJoiningTables": true
```

The table connects:

```text
Student
   │
   │
   ▼
course_student
   ▲
   │
   │
Course
```

which represents:

```text
Student >────────< Course
          N : M
```

The same mechanism can be used for other many-to-many relationships.

For example:

```text
Student >────────< Club
```

through:

```text
student_club
```

---

# Joining Tables

The schema explicitly supports joining tables using:

```json
"isJoiningTables": true
```

A joining table can contain additional attributes.

For example:

```json
{
  "name": "Enrollment",
  "table": {
    "isJoiningTables": true,
    "name": "course_student",
    "columns": [
      {
        "name": "student_id",
        "type": "BIGINT",
        "constraints": [
          "NOT NULL",
          "FOREIGN KEY"
        ]
      },
      {
        "name": "course_id",
        "type": "BIGINT",
        "constraints": [
          "NOT NULL",
          "FOREIGN KEY"
        ]
      },
      {
        "name": "enrolled_at",
        "type": "TIMESTAMP",
        "constraints": [
          "NOT NULL"
        ]
      }
    ]
  }
}
```

This is particularly useful because the relationship itself can contain additional information:

```text
Student ─── Enrollment ─── Course
               │
               └── enrolled_at
```

---

# Query Generator

The **Query Generator** converts the JSON schema into SQL statements.

The pipeline is:

```text
Entity JSON
     ↓
Schema Parsing
     ↓
Table Metadata
     ↓
Column Metadata
     ↓
Constraints
     ↓
Foreign Keys
     ↓
SQL Generation
```

The generated SQL represents the tables described by the JSON schema.

---

# Foreign Key Handling

Foreign keys introduce dependencies between tables.

For example:

```text
departments
     │
     │ id
     ▼
courses.department_id
```

The `courses` table depends on the `departments` table.

Similarly:

```text
courses
   │
   ├── department_id
   └── instructor_id

assignments
   │
   └── course_id

exams
   │
   └── course_id
```

The query generator accounts for these relationships while creating the database schema.

The goal is to avoid attempting to create dependent foreign-key relationships before their referenced tables are available.

---

# JDBC Execution

Generated SQL is executed using **JDBC**.

The query generator therefore does not stop at producing SQL strings.

The process is:

```text
JSON Schema
     ↓
SQL Generation
     ↓
Foreign Key Handling
     ↓
JDBC
     ↓
Configured Database
     ↓
Tables Created
```

This allows the JSON schema to directly produce a database structure.

---

# Example

Given:

```json
{
  "name": "Department",
  "table": {
    "name": "departments",
    "columns": [
      {
        "name": "id",
        "type": "BIGINT",
        "constraints": [
          "PRIMARY KEY",
          "AUTO INCREMENT"
        ]
      },
      {
        "name": "name",
        "type": "VARCHAR",
        "size": 150,
        "constraints": [
          "NOT NULL",
          "UNIQUE"
        ]
      }
    ]
  }
}
```

The query generator can produce SQL conceptually equivalent to:

```sql
CREATE TABLE departments (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL UNIQUE
);
```

The generated query is then executed through JDBC against the configured database.

---

# End-to-End Example

Consider the following model:

```text
                    Department
                        │
                        │ 1
                        │
                        │ N
                        ▼
                      Course
                     /      \
                    /        \
                   N          N
                  /            \
                 ▼              ▼
          Assignment           Exam


Student ─────── StudentProfile
   │
   │ N
   │
   ▼
 Course

Student >────────< Club
         student_club
```

The JSON schema represents this database model.

The engine then produces:

```text
                    Entity JSON
                         │
                         ▼
                Spring Schema Engine
                         │
              ┌──────────┴──────────┐
              │                     │
              ▼                     ▼
       Class Generator        Query Generator
              │                     │
              ▼                     ▼
          entity/                  SQL
          *.java                    │
                                    ▼
                                   JDBC
                                    │
                                    ▼
                                Database
```

---

# Output

The project generates two primary outputs.

## Java Output

The generated Java entity classes are placed under:

```text
entity/
```

Example:

```text
entity/
├── Student.java
├── StudentProfile.java
├── Department.java
├── Instructor.java
├── Course.java
├── Assignment.java
├── Exam.java
├── Club.java
└── ...
```

---

## Database Output

The generated SQL is executed against the configured database.

The resulting database contains tables such as:

```text
students
student_profiles
departments
instructors
courses
assignments
exams
course_student
clubs
student_club
```

along with their configured columns, constraints, and foreign-key relationships.

---

# Design

The project follows a metadata-driven design.

The JSON schema is parsed into an internal representation containing information about:

```text
Entities
   │
   ├── Tables
   │    ├── Columns
   │    ├── Types
   │    └── Constraints
   │
   └── Relationships
        ├── Foreign Keys
        └── Joining Tables
```

Both generators consume this metadata rather than independently interpreting the JSON.

```text
                 JSON
                  │
                  ▼
            Schema Parser
                  │
                  ▼
          Internal Metadata
             /          \
            /            \
           ▼              ▼
    Class Generator   Query Generator
           │              │
           ▼              ▼
      Java Entities      SQL
                           │
                           ▼
                          JDBC
```

This keeps the Java and database generation processes based on the same schema definition.

---

# Project Structure

A conceptual structure of the project is:

```text
Spring-Schema-Engine/
│
├── src/
│   └── main/
│       └── java/
│           └── ...
│
├── input/
│   └── entities.json
│
├── entity/
│   └── generated Java entities
│
├── README.md
└── ...
```

The exact source-package structure depends on the current implementation.

---

# Technology Stack

### Language

* Java

### Libraries / Technologies

* Spring
* Jackson
* JDBC

### Core Concepts

* JSON parsing
* Metadata-driven code generation
* Java source generation
* SQL generation
* Relational database modeling
* Foreign key handling
* Entity relationship inference
* JDBC
* Database schema generation

---

# Why JSON as the Source of Truth?

The central idea of the project is to avoid maintaining the same database information in multiple places.

Without a schema-driven approach:

```text
Java Entity
      +
ORM Mapping
      +
SQL Schema
      +
Database
```

must be kept consistent manually.

With Spring Schema Engine:

```text
                 JSON Schema
                      │
             ┌────────┴────────┐
             ▼                 ▼
       Java Entities       SQL Schema
             │                 │
             ▼                 ▼
        Application         Database
```

The schema becomes the authoritative definition of the model.

---

# Use Cases

Spring Schema Engine can be useful for:

* Rapidly creating entity classes for new backend projects
* Generating database schemas from structured metadata
* Keeping Java entity definitions and database structures aligned
* Prototyping Spring applications
* Generating repetitive entity boilerplate
* Exploring metadata-driven backend development
* Learning about ORM relationships and relational database modeling

---

# Limitations

The project is focused on **initial schema and entity generation**.

It is not intended to replace a full database migration system.

Production database systems may additionally require:

* Schema versioning
* Incremental migrations
* Rollbacks
* Data migration
* Schema diffing
* Migration history
* Backward-compatible schema changes

These are separate concerns from generating the initial Java and database structure from metadata.

---

# Future Improvements

Possible future extensions include:

* Schema validation before generation
* Database schema diffing
* Migration generation
* Composite primary key support
* Index generation
* Additional SQL constraints
* More database dialects
* Circular foreign-key dependency handling
* CLI interface
* Configurable Java package generation
* Configurable output directories
* Schema versioning
* Generated repository/service layers
* Support for additional ORM annotations

---

# Summary

Spring Schema Engine explores a **schema-first approach to backend development**.

A single JSON schema describes:

```text
Entities
Tables
Columns
Types
Constraints
Foreign Keys
Joining Tables
```

The engine transforms this metadata into:

```text
                Entity JSON
                     │
                     ▼
          ┌─────────────────────┐
          │ Spring Schema Engine │
          └──────────┬──────────┘
                     │
             ┌───────┴───────┐
             │               │
             ▼               ▼
      Class Generator   Query Generator
             │               │
             ▼               ▼
       Java Entities        SQL
             │               │
             │              JDBC
             │               │
             ▼               ▼
         entity/           Database
```

The project combines **Java code generation, relational schema modeling, relationship inference, SQL generation, and JDBC execution** around a single metadata source.

---

## Author

**Prem Choithani**

GitHub: [prem-choithani23](https://github.com/prem-choithani23)
