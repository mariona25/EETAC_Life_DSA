package edu.upc.dsa.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class ObjectHelper {

    public static String[] getFields(Object entity) {
        Class<?> theClass = entity.getClass();
        Field[] fields = theClass.getDeclaredFields();
        List<String> fieldNames = new ArrayList<>();

        for (Field f : fields) {
            // Ignorem llistes (com passedMinigames) perquè no van a una columna SQL directa
            if (!List.class.isAssignableFrom(f.getType())) {
                fieldNames.add(f.getName());
            }
        }
        return fieldNames.toArray(new String[0]);
    }

    public static void setter(Object object, String property, Object value) {
        if (value == null) return;
        Class<?> theClass = object.getClass();
        try {
            Field field = theClass.getDeclaredField(property);
            Class<?> fieldType = field.getType();
            String capProp = property.substring(0, 1).toUpperCase() + property.substring(1);

            // Tractament especial per a booleans com "isGraduated" -> setter "setGraduated"
            String setterName;
            if (property.startsWith("is") && property.length() > 2 && Character.isUpperCase(property.charAt(2))) {
                setterName = "set" + property.substring(2);
            } else {
                setterName = "set" + capProp;
            }

            Method method = theClass.getMethod(setterName, fieldType);

            // Conversions de tipus habituals de JDBC
            if ((fieldType == int.class || fieldType == Integer.class) && value instanceof Number) {
                method.invoke(object, ((Number) value).intValue());
            } else if ((fieldType == double.class || fieldType == Double.class) && value instanceof Number) {
                method.invoke(object, ((Number) value).doubleValue());
            } else if (fieldType == boolean.class || fieldType == Boolean.class) {
                if (value instanceof Boolean) {
                    method.invoke(object, value);
                } else if (value instanceof Number) {
                    method.invoke(object, ((Number) value).intValue() != 0);
                }
            } else {
                method.invoke(object, value);
            }
        } catch (NoSuchFieldException e) {
            // Ignorem columnes extra si n'hi hagués
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Object getter(Object object, String property) {
        Class<?> theClass = object.getClass();
        try {
            String capProp = property.substring(0, 1).toUpperCase() + property.substring(1);
            Method method;
            try {
                method = theClass.getMethod("get" + capProp);
            } catch (NoSuchMethodException e) {
                // Per a getters booleans estil isGraduated()
                method = theClass.getMethod(property);
            }
            return method.invoke(object);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}