package com.example.techshop.domain;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class Order implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private double totalPrice;

    // user id
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String receiverName;

    private String receiverAddress;

    private String receiverPhone;

    private String status;

    private String paymentMethod;

    private String paymentStatus;

    private String return_url;

    private String cancel_url;

    private LocalDateTime orderDate;

    private LocalDateTime updateDate;

    @OneToMany(mappedBy = "order")
    List<OrderDetail> orderDetails;

    public Date getOrderDateAsDate() {
        if (orderDate == null) return null;
        return Date.from(orderDate.atZone(ZoneId.systemDefault()).toInstant());
    }

}
