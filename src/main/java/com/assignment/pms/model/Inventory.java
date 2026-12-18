package com.assignment.pms.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
@Entity
public class Inventory {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne @JoinColumn(name="product_id", unique=true, nullable=false) private Product product;
 @Min(0) private int quantity;
 public Inventory() {}
 public Long getId(){return id;} public Product getProduct(){return product;} public void setProduct(Product p){product=p;}
 public int getQuantity(){return quantity;} public void setQuantity(int q){quantity=q;}
}
