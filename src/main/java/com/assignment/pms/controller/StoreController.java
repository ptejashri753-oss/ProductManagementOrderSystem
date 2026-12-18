package com.assignment.pms.controller;

import com.assignment.pms.model.*;
import com.assignment.pms.service.StoreService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class StoreController {
 private final StoreService service;
 public StoreController(StoreService service){this.service=service;}
 private String currentUser(Authentication a){return a==null?"guest":a.getName();}

 @GetMapping("/products") public List<Product> products(){return service.products();}
 @PostMapping("/products") @PreAuthorize("hasAnyRole('ADMIN','SUPER_ADMIN')") public Product addProduct(@Valid @RequestBody Product p){return service.addProduct(p);}
 @PutMapping("/products/{id}") @PreAuthorize("hasAnyRole('ADMIN','SUPER_ADMIN')") public Product updateProduct(@PathVariable Long id,@Valid @RequestBody Product p){return service.updateProduct(id,p);}
 @DeleteMapping("/products/{id}") @PreAuthorize("hasAnyRole('ADMIN','SUPER_ADMIN')") public Map<String,String> deleteProduct(@PathVariable Long id){service.deleteProduct(id);return Map.of("message","Product deleted");}
 @GetMapping("/categories") public List<Category> categories(){return service.categories();}
 @PostMapping("/categories") @PreAuthorize("hasRole('SUPER_ADMIN')") public Category addCategory(@Valid @RequestBody Category c){return service.addCategory(c);}
 @PutMapping("/inventory/{productId}") @PreAuthorize("hasAnyRole('ADMIN','SUPER_ADMIN')") public Inventory inventory(@PathVariable Long productId,@RequestBody Map<String,Integer> body){return service.setInventory(productId,body.getOrDefault("quantity",0));}

 @GetMapping("/cart") public List<CartItem> cart(Authentication a){return service.getCart(currentUser(a));}
 @PostMapping("/cart") public CartItem addCart(Authentication a,@RequestBody Map<String,Integer> body){return service.addCart(currentUser(a),body.get("productId").longValue(),body.get("quantity"));}
 @DeleteMapping("/cart/{id}") public Map<String,String> removeCart(@PathVariable Long id){service.removeCart(id);return Map.of("message","Cart item removed");}
 @GetMapping("/addresses") public List<Address> addresses(Authentication a){return service.addresses(currentUser(a));}
 @PostMapping("/addresses") public Address address(Authentication a,@Valid @RequestBody Address address){return service.addAddress(currentUser(a),address);}
 @PostMapping("/checkout") public CustomerOrder checkout(Authentication a){return service.checkout(currentUser(a));}
 @GetMapping("/orders") public List<CustomerOrder> orders(Authentication a){return service.orders(currentUser(a));}
 @GetMapping("/admin/orders") @PreAuthorize("hasAnyRole('ADMIN','SUPER_ADMIN')") public List<CustomerOrder> allOrders(){return service.allOrders();}
}
