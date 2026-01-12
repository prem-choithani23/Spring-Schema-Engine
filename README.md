Spring Schema Engine is a schema-driven Java code generation engine that converts declarative JSON metadata into fully-related Java entity classes within seconds.

The engine focuses on relational correctness, automatically inferring and resolving 1–1, 1–M, and M–M relationships using proper foreign key, uniqueness, and join-table semantics.
It is designed as a metadata-first foundation for ORM and persistence tooling, rather than a runtime ORM itself.\\



Architecture:


JSON Schema
   │
   ▼
Metadata Model
   │
   ▼
Relational Mapping Engine
   │
   ▼
Java Entity Generator
   │
   ▼
Generated .java Files (with relations)
