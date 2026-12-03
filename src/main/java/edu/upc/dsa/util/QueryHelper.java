package edu.upc.dsa.util;

import java.util.HashMap;
import java.util.Map;

public class QueryHelper {

    public static String createQueryINSERT(Object entity) {
        StringBuilder sb = new StringBuilder("INSERT INTO ");
        sb.append(entity.getClass().getSimpleName()).append(" (");

        String[] fields = ObjectHelper.getFields(entity);
        for (int i = 0; i < fields.length; i++) {
            sb.append(fields[i]);
            if (i < fields.length - 1) sb.append(", ");
        }

        sb.append(") VALUES (");
        for (int i = 0; i < fields.length; i++) {
            sb.append("?");
            if (i < fields.length - 1) sb.append(", ");
        }
        sb.append(")");
        return sb.toString();
    }

    public static String createQuerySELECT(Class<?> theClass, String idFieldName) {
        return "SELECT * FROM " + theClass.getSimpleName() + " WHERE " + idFieldName + " = ?";
    }

    public static String createQueryUPDATE(Object entity, String idFieldName) {
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(entity.getClass().getSimpleName()).append(" SET ");

        String[] fields = ObjectHelper.getFields(entity);
        boolean first = true;
        for (String field : fields) {
            if (field.equals(idFieldName)) continue;
            if (!first) sb.append(", ");
            sb.append(field).append(" = ?");
            first = false;
        }

        sb.append(" WHERE ").append(idFieldName).append(" = ?");
        return sb.toString();
    }

    public static String createQueryDELETE(Class<?> theClass, String idFieldName) {
        return "DELETE FROM " + theClass.getSimpleName() + " WHERE " + idFieldName + " = ?";
    }

    public static String createSelectFindAll(Class<?> theClass, HashMap<String, Object> params) {
        StringBuilder sb = new StringBuilder("SELECT * FROM ");
        sb.append(theClass.getSimpleName()).append(" WHERE 1=1");

        if (params != null) {
            for (Map.Entry<String, Object> entry : params.entrySet()) {
                sb.append(" AND ").append(entry.getKey()).append(" = ?");
            }
        }
        return sb.toString();
    }
}