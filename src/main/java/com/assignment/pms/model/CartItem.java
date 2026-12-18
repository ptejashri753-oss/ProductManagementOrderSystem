package com.assignment.pms.model;
import jakarta.persistence.*;
@Entity
public class CartItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String username;
 @ManyToOne(optional=false) private Product product;
 private int quantity;
 public CartItem() {}
 public Long getId(){return id;} public String getUsername(){return username;} public void setUsername(String v){username=v;}
 public Product getProduct(){return product;} public void setProduct(Product v){product=v;}
 public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
}
