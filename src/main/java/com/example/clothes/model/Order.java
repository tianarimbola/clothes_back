package com.example.clothes.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name ="orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="order_id")
    private Integer order_id;

    @ManyToOne
    @JoinColumn(name = "custom_id")
    private Custommer custommer;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(name = "order_date")
    private Date order_date;

    @Column(name = "order_statut")
    private String order_statut;

    @Column(name = "order_place")
    private String order_place;

}
