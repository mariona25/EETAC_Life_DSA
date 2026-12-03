package edu.upc.dsa.domain.models;

import java.sql.Timestamp;
import java.util.Date;

public class CafeteriaOrder {
    private int idOrder;
    private int userId;
    private int producteId;
    private Timestamp orderDate;

    public CafeteriaOrder() {
        this.orderDate = new Timestamp(new Date().getTime());
    }

    public CafeteriaOrder(int userId, int producteId) {
        this();
        this.userId = userId;
        this.producteId = producteId;
    }

    public int getIdOrder() { return idOrder; }
    public void setIdOrder(int idOrder) { this.idOrder = idOrder; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getProducteId() { return producteId; }
    public void setProducteId(int producteId) { this.producteId = producteId; }

    public Timestamp getOrderDate() { return orderDate; }
    public void setOrderDate(Timestamp orderDate) { this.orderDate = orderDate; }

    @Override
    public String toString() {
        return "CafeteriaOrder [idOrder=" + idOrder + ", userId=" + userId + ", producteId=" + producteId + ", orderDate=" + orderDate + "]";
    }
}