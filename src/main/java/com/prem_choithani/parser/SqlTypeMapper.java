
package com.prem_choithani.parser;

public final class SqlTypeMapper {

    private SqlTypeMapper() {}

    public static String toJavaType(SqlType sqlType) {

        if (sqlType == null) {
            throw new IllegalArgumentException("SqlType cannot be null");
        }

        switch (sqlType) {

            /* =========================
               INTEGER TYPES
               ========================= */
            case TINYINT:
            case SMALLINT:
            case INT:
            case INTEGER:
                return "Integer";

            case BIGINT:
            case SERIAL:
            case BIGSERIAL:
                return "Long";

            /* =========================
               FLOATING POINT
               ========================= */
            case FLOAT:
            case REAL:
                return "Float";

            case DOUBLE:
            case DOUBLE_PRECISION:
                return "Double";

            /* =========================
               DECIMAL / MONEY
               ========================= */
            case DECIMAL:
            case NUMERIC:
                return "BigDecimal";

            /* =========================
               STRING TYPES
               ========================= */
            case CHAR:
            case VARCHAR:
            case VARCHAR2:
            case TEXT:
            case TINYTEXT:
            case MEDIUMTEXT:
            case LONGTEXT:
            case CLOB:
            case NCLOB:
                return "String";

            /* =========================
               BOOLEAN
               ========================= */
            case BOOLEAN:
            case BOOL:
            case BIT:
                return "Boolean";

            /* =========================
               DATE / TIME
               ========================= */
            case DATE:
                return "LocalDate";

            case TIME:
                return "LocalTime";

            case DATETIME:
            case TIMESTAMP:
            case TIMESTAMPTZ:
                return "LocalDateTime";

            case INTERVAL:
                return "Duration";

            case YEAR:
                return "Year";

            /* =========================
               BINARY / BLOB
               ========================= */
            case BINARY:
            case VARBINARY:
            case BLOB:
            case TINYBLOB:
            case MEDIUMBLOB:
            case LONGBLOB:
            case BYTEA:
            case RAW:
                return "byte[]";

            /* =========================
               JSON / XML
               ========================= */
            case JSON:
            case JSONB:
            case XML:
                return "String";

            /* =========================
               ENUM / SET / CUSTOM
               ========================= */
            case ENUM:
            case SET:
            case DOMAIN:
                return "String";

            /* =========================
               SPATIAL
               ========================= */
            case GEOMETRY:
            case POINT:
            case LINESTRING:
            case POLYGON:
            case GEOGRAPHY:
                return "Object";

            default:
                throw new UnsupportedOperationException(
                        "No Java type mapping defined for SqlType: " + sqlType
                );
        }
    }
}
