package com.prem_choithani.parser;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum SqlConstraint {

    /* =========================
       CORE CONSTRAINTS
       ========================= */
    NOT_NULL,
    NULL,
    UNIQUE,
    PRIMARY_KEY,
    FOREIGN_KEY,
    CHECK,
    DEFAULT,

    /* =========================
       AUTO / GENERATED
       ========================= */
    AUTO_INCREMENT,
    IDENTITY,
    GENERATED,

    /* =========================
       FOREIGN KEY ACTIONS
       ========================= */
    ON_DELETE_CASCADE,
    ON_DELETE_RESTRICT,
    ON_DELETE_SET_NULL,
    ON_DELETE_SET_DEFAULT,
    ON_DELETE_NO_ACTION,

    ON_UPDATE_CASCADE,
    ON_UPDATE_RESTRICT,
    ON_UPDATE_SET_NULL,
    ON_UPDATE_SET_DEFAULT,
    ON_UPDATE_NO_ACTION,

    /* =========================
       POSTGRES-SPECIFIC
       ========================= */
    DEFERRABLE,
    INITIALLY_DEFERRED,
    INITIALLY_IMMEDIATE,

    /* =========================
       MYSQL / ENGINE MODIFIERS
       ========================= */
    UNSIGNED,
    ZEROFILL,

    /* =========================
       COLLATION / CHARSET
       ========================= */
    COLLATE,
    CHARACTER_SET;



    @JsonCreator
    public static SqlConstraint fromString(String value) {
        try {
            return SqlConstraint.valueOf(
                    value.trim().toUpperCase().replace(' ', '_')
            );
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Unsupported SQL constraint: " + value
            );
        }
    }

    public String toSql() {
        return name().replace('_', ' ');
    }

    public String toString(){
        return toSql();
    }

}

