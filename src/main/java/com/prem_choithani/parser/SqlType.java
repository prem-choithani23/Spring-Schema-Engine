package com.prem_choithani.parser;

public enum SqlType {

    /* =========================
       NUMERIC — INTEGER
       ========================= */
    TINYINT,
    SMALLINT,
    INT,
    INTEGER,
    BIGINT,
    SERIAL,
    BIGSERIAL,

    /* =========================
       NUMERIC — DECIMAL / FLOAT
       ========================= */
    FLOAT,
    REAL,
    DOUBLE,
    DOUBLE_PRECISION,
    DECIMAL,
    NUMERIC,

    /* =========================
       CHARACTER / STRING
       ========================= */
    CHAR,
    VARCHAR,
    VARCHAR2,
    TEXT,
    TINYTEXT,
    MEDIUMTEXT,
    LONGTEXT,
    CLOB,
    NCLOB,

    /* =========================
       BOOLEAN
       ========================= */
    BOOLEAN,
    BOOL,
    BIT,

    /* =========================
       DATE & TIME
       ========================= */
    DATE,
    TIME,
    DATETIME,
    TIMESTAMP,
    TIMESTAMPTZ,
    INTERVAL,
    YEAR,

    /* =========================
       BINARY / LOB
       ========================= */
    BINARY,
    VARBINARY,
    BLOB,
    TINYBLOB,
    MEDIUMBLOB,
    LONGBLOB,
    BYTEA,
    RAW,

    /* =========================
       JSON / XML
       ========================= */
    JSON,
    JSONB,
    XML,

    /* =========================
       ENUM / SET / CUSTOM
       ========================= */
    ENUM,
    SET,
    DOMAIN,

    /* =========================
       SPATIAL / GIS
       ========================= */
    GEOMETRY,
    POINT,
    LINESTRING,
    POLYGON,
    GEOGRAPHY
}
