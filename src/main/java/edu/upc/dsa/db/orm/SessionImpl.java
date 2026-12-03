package edu.upc.dsa.db.orm;

import edu.upc.dsa.util.ObjectHelper;
import edu.upc.dsa.util.QueryHelper;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SessionImpl implements Session {
    private final Connection conn;

    public SessionImpl(Connection conn) {
        this.conn = conn;
    }

    // El primer camp declarat a cada model (idUser, idItem, idOrder) actua com a clau primària
    private String getIdFieldName(Class<?> theClass) {
        return theClass.getDeclaredFields()[0].getName();
    }

    @Override
    public void save(Object entity) {
        String insertQuery = QueryHelper.createQueryINSERT(entity);
        String idField = getIdFieldName(entity.getClass());

        try (PreparedStatement pstm = conn.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS)) {
            String[] fields = ObjectHelper.getFields(entity);
            int i = 1;
            for (String field : fields) {
                if (field.equals(idField)) {
                    pstm.setObject(i++, 0); // 0 perquè MariaDB faci AUTO_INCREMENT
                } else {
                    pstm.setObject(i++, ObjectHelper.getter(entity, field));
                }
            }
            pstm.executeUpdate();

            // Recuperem l'ID autogenerat per MariaDB i l'assignem a l'objecte Java
            try (ResultSet rs = pstm.getGeneratedKeys()) {
                if (rs.next()) {
                    ObjectHelper.setter(entity, idField, rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void close() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Object get(Class<?> theClass, Object ID) {
        String idField = getIdFieldName(theClass);
        String sql = QueryHelper.createQuerySELECT(theClass, idField);

        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setObject(1, ID);
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToObject(rs, theClass);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void update(Object object) {
        String idField = getIdFieldName(object.getClass());
        String sql = QueryHelper.createQueryUPDATE(object, idField);

        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            String[] fields = ObjectHelper.getFields(object);
            int i = 1;
            for (String field : fields) {
                if (field.equals(idField)) continue;
                pstm.setObject(i++, ObjectHelper.getter(object, field));
            }
            pstm.setObject(i, ObjectHelper.getter(object, idField));
            pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Object object) {
        String idField = getIdFieldName(object.getClass());
        String sql = QueryHelper.createQueryDELETE(object.getClass(), idField);

        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setObject(1, ObjectHelper.getter(object, idField));
            pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public <T> List<T> findAll(Class<T> theClass) {
        return findAll(theClass, null);
    }

    @Override
    public <T> List<T> findAll(Class<T> theClass, HashMap<String, Object> params) {
        String sql = QueryHelper.createSelectFindAll(theClass, params);
        return query(sql, theClass, params);
    }

    @Override
    public <T> List<T> query(String query, Class<T> theClass, HashMap<String, Object> params) {
        List<T> resultList = new ArrayList<>();
        try (PreparedStatement pstm = conn.prepareStatement(query)) {
            if (params != null) {
                int i = 1;
                for (Object value : params.values()) {
                    pstm.setObject(i++, value);
                }
            }
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    resultList.add(mapResultSetToObject(rs, theClass));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultList;
    }

    private <T> T mapResultSetToObject(ResultSet rs, Class<T> theClass) throws Exception {
        T instance = theClass.getDeclaredConstructor().newInstance();
        ResultSetMetaData rsmd = rs.getMetaData();
        int numColumns = rsmd.getColumnCount();

        for (int i = 1; i <= numColumns; i++) {
            String columnName = rsmd.getColumnName(i);
            Object value = rs.getObject(i);
            ObjectHelper.setter(instance, columnName, value);
        }
        return instance;
    }
}