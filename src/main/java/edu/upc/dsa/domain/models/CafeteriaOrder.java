package edu.upc.dsa.domain.models;
import javax.persistence.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

/**
 * Data Transfer Object (DTO) representing a cafeteria purchase order.
 * Receives the producteId from the client JSON request and gets populated with the authenticated userId on the server.
 */
@Entity
@Table(name = "cafeteria_orders")
public class CafeteriaOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int idOrder;
    @Column(name = "user_id", nullable = false)
    private int userId;
    @Column(name = "producte_id", nullable = false)
    private int producteId;

    // Relació Foreign Key amb User + ON DELETE CASCADE
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JsonIgnore
    private User user;

    // Relació Foreign Key amb CafeteriaItem + ON DELETE CASCADE
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producte_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JsonIgnore
    private CafeteriaItem item;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "order_date", nullable = false)
    private Date orderDate;

    // Empty constructor required by Jersey/Jackson for JSON serialization
    public CafeteriaOrder() {
        this.orderDate = new Date();
    }

    public CafeteriaOrder(int userId, int producteId) {
        this();
        this.userId = userId;
        this.producteId = producteId;
    }

    // Getters and Setters
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getProducteId() { return producteId; }
    public void setProducteId(int producteId) { this.producteId = producteId; }

    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }

    @Override
    public String toString() {
        return "CafeteriaOrder [idOrder=" + idOrder + ", userId=" + userId + ", producteId=" + producteId + ", orderDate=" + orderDate + "]";
    }
}