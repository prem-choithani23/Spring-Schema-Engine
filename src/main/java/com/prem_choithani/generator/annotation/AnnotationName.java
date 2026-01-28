package com.prem_choithani.generator.annotation;

/**
 * Represents all supported JPA / Hibernate annotations
 * that can be generated programmatically.
 */
public enum AnnotationName {

    /* =========================
       ENTITY & TABLE
       ========================= */
    ENTITY,                 // @Entity
    TABLE,                  // @Table

    /* =========================
       PRIMARY KEY
       ========================= */
    ID,                     // @Id
    EMBEDDED_ID,            // @EmbeddedId
    ID_CLASS,               // @IdClass

    /* =========================
       COLUMN & FIELD
       ========================= */
    COLUMN,                 // @Column
    BASIC,                  // @Basic
    TRANSIENT,              // @Transient
    LOB,                    // @Lob

    /* =========================
       VALUE GENERATION
       ========================= */
    GENERATED_VALUE,        // @GeneratedValue
    SEQUENCE_GENERATOR,     // @SequenceGenerator
    TABLE_GENERATOR,        // @TableGenerator

    /* =========================
       RELATIONSHIPS
       ========================= */
    ONE_TO_ONE,             // @OneToOne
    ONE_TO_MANY,            // @OneToMany
    MANY_TO_ONE,            // @ManyToOne
    MANY_TO_MANY,           // @ManyToMany
    JOIN_COLUMN,            // @JoinColumn
    JOIN_COLUMNS,           // @JoinColumns
    JOIN_TABLE,             // @JoinTable
    MAP_KEY,                // @MapKey
    MAP_KEY_COLUMN,         // @MapKeyColumn

    /* =========================
       INHERITANCE
       ========================= */
    INHERITANCE,            // @Inheritance
    DISCRIMINATOR_COLUMN,   // @DiscriminatorColumn
    DISCRIMINATOR_VALUE,    // @DiscriminatorValue
    MAPPED_SUPERCLASS,      // @MappedSuperclass

    /* =========================
       CONSTRAINTS & VALIDATION
       ========================= */
    UNIQUE_CONSTRAINT,      // @UniqueConstraint
    CHECK,                  // @Check (Hibernate)
    NOT_NULL,               // @NotNull (Bean Validation)

    /* =========================
       FETCH & CASCADE
       ========================= */
    FETCH,                  // FetchType
    CASCADE,                // CascadeType

    /* =========================
       TEMPORAL & ENUM
       ========================= */
    TEMPORAL,               // @Temporal
    ENUMERATED,             // @Enumerated

    /* =========================
       VERSIONING
       ========================= */
    VERSION,                // @Version

    /* =========================
       INDEXING
       ========================= */
    INDEX,                  // @Index
    INDEXES,                // @Indexes

    /* =========================
       AUDITING (Hibernate)
       ========================= */
    CREATION_TIMESTAMP,     // @CreationTimestamp
    UPDATE_TIMESTAMP,       // @UpdateTimestamp

    /* =========================
       JSON / CUSTOM TYPES
       ========================= */
    TYPE,                   // @Type (Hibernate)
    CONVERT,                // @Convert
    CONVERTER ,             // @Converter
    OVERRIDE;


    public String toAnnotation() {
        String[] parts = name().toLowerCase().split("_");
        StringBuilder sb = new StringBuilder("@");

        for (String part : parts) {
            sb.append(Character.toUpperCase(part.charAt(0)))
                    .append(part.substring(1));
        }

        return sb.toString();
    }

    @Override
    public String toString() {
        return toAnnotation();
    }
}
