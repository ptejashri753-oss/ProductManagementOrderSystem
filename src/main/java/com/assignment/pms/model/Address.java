package com.assignment.pms.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
@Entity
public class Address {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String username;
 @NotBlank private String line1;
 @NotBlank private String city;
 @NotBlank private String postalCode;
 public Address() {}
 public Long getId(){return id;} public String getUsername(){return username;} public void setUsername(String v){username=v;}
 public String getLine1(){return line1;} public void setLine1(String v){line1=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
 public String getPostalCode(){return postalCode;} public void setPostalCode(String v){postalCode=v;}
}
