package com.assignment.pms.service;

import com.assignment.pms.exception.ResourceNotFoundException;
import com.assignment.pms.model.*;
import com.assignment.pms.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StoreService {
 private final ProductRepository products; private final CategoryRepository categories; private final InventoryRepository inventory;
 private final CartItemRepository cart; private final AddressRepository addresses; private final OrderRepository orders;
 public StoreService(ProductRepository p,CategoryRepository c,InventoryRepository i,CartItemRepository ca,AddressRepository a,OrderRepository o){
  products=p;categories=c;inventory=i;cart=ca;addresses=a;orders=o;
 }
 public List<Product> products(){return products.findByEnabledTrue();}
 public Product addProduct(Product p){return products.save(p);}
 public Product updateProduct(Long id,Product p){Product old=products.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found")); old.setName(p.getName());old.setDescription(p.getDescription());old.setPrice(p.getPrice());old.setEnabled(p.isEnabled());old.setCategory(p.getCategory());return products.save(old);}
 public void deleteProduct(Long id){products.delete(products.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found")));}
 public List<Category> categories(){return categories.findAll();}
 public Category addCategory(Category c){return categories.save(c);}
 public Inventory setInventory(Long productId,int quantity){if(quantity<0)throw new IllegalArgumentException("Quantity cannot be negative"); Product p=products.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product not found")); Inventory i=inventory.findByProductId(productId).orElseGet(Inventory::new);i.setProduct(p);i.setQuantity(quantity);return inventory.save(i);}
 public List<CartItem> getCart(String user){return cart.findByUsername(user);}
 public CartItem addCart(String user,Long productId,int qty){if(qty<1)throw new IllegalArgumentException("Quantity must be at least 1");Product p=products.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product not found"));if(!p.isEnabled())throw new IllegalArgumentException("Product is disabled");CartItem item=cart.findByUsernameAndProductId(user,productId).orElseGet(CartItem::new);item.setUsername(user);item.setProduct(p);item.setQuantity(item.getQuantity()+qty);return cart.save(item);}
 public void removeCart(Long id){cart.deleteById(id);}
 public Address addAddress(String user,Address a){a.setUsername(user);return addresses.save(a);}
 public List<Address> addresses(String user){return addresses.findByUsername(user);}
 @Transactional public CustomerOrder checkout(String user){
  List<CartItem> items=cart.findByUsername(user);if(items.isEmpty())throw new IllegalArgumentException("Cart is empty");
  BigDecimal total=BigDecimal.ZERO;
  for(CartItem item:items){Inventory inv=inventory.findByProductId(item.getProduct().getId()).orElseThrow(()->new IllegalArgumentException("Inventory not configured for "+item.getProduct().getName()));if(inv.getQuantity()<item.getQuantity())throw new IllegalArgumentException("Insufficient inventory for "+item.getProduct().getName());total=total.add(item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));}
  for(CartItem item:items){Inventory inv=inventory.findByProductId(item.getProduct().getId()).orElseThrow();inv.setQuantity(inv.getQuantity()-item.getQuantity());inventory.save(inv);}
  CustomerOrder order=new CustomerOrder();order.setUsername(user);order.setStatus("PLACED");order.setTotal(total);order.setCreatedAt(LocalDateTime.now());CustomerOrder saved=orders.save(order);cart.deleteByUsername(user);return saved;
 }
 public List<CustomerOrder> orders(String user){return orders.findByUsername(user);}
 public List<CustomerOrder> allOrders(){return orders.findAll();}
}
