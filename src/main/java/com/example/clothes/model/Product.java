package com.example.clothes.model;

import jakarta.persistence.*;
import org.w3c.dom.Text;

import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name ="product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="product_id")
    private Integer product_id;

    @ManyToOne
    @JoinColumn(name = "admin_id")
    private Admin admin_id;

    @ManyToOne
    @JoinColumn(name = "type_id")
    private Type type_id;

    @ManyToOne
    @JoinColumn(name = "size_id")
    private Size size_id;

    @Column(name = "product_name")
    private String product_name;

    @Column(name = "product_price")
    private BigInteger product_price;

    @Column(name = "product_date")
    private Date product_date;

    @Column(name = "product_quantity")
    private BigInteger product_quantity;

    @Column(name = "url_image")
    private String url_image;

    public Integer getProduct_id() {
        return product_id;
    }

    public void setProduct_id(Integer product_id) {
        this.product_id = product_id;
    }

    public Admin getAdmin_id() {
        return admin_id;
    }

    public void setAdmin_id(Admin admin_id) {
        this.admin_id = admin_id;
    }

    public Type getType_id() {
        return type_id;
    }

    public void setType_id(Type type_id) {
        this.type_id = type_id;
    }

    public Size getSize_id() {
        return size_id;
    }

    public void setSize_id(Size size_id) {
        this.size_id = size_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public BigInteger getProduct_price() {
        return product_price;
    }

    public void setProduct_price(BigInteger product_price) {
        this.product_price = product_price;
    }

    public Date getProduct_date() {
        return product_date;
    }

    public void setProduct_date(Date product_date) {
        this.product_date = product_date;
    }

    public BigInteger getProduct_quantity() {
        return product_quantity;
    }

    public void setProduct_quantity(BigInteger product_quantity) {
        this.product_quantity = product_quantity;
    }

    public String getUrl_image() {
        return url_image;
    }

    public void setUrl_image(String url_image) {
        this.url_image = url_image;
    }
}
