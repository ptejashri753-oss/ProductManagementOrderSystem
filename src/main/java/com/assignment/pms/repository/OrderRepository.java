package com.assignment.pms.repository;
import com.assignment.pms.model.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OrderRepository extends JpaRepository<CustomerOrder,Long> { List<CustomerOrder> findByUsername(String username); }
