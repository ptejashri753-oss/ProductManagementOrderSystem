package com.assignment.pms.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name;
 @Column(length=1000) private String description;
 @NotNull @DecimalMin("0.0") private BigDecimal price;
 private boolean enabled=true;
 @ManyToOne @JoinColumn(name="category_id") private Category category;
 public Product() {}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
 public boolean isEnabled(){return enabled;} public void setEnabled(boolean v){enabled=v;}
 public Category getCategory(){return category;} public void setCategory(Category v){category=v;}
}
