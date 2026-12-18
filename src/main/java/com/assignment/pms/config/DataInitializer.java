package com.assignment.pms.config;

import com.assignment.pms.model.Category;
import com.assignment.pms.model.Inventory;
import com.assignment.pms.model.Product;
import com.assignment.pms.repository.CategoryRepository;
import com.assignment.pms.repository.InventoryRepository;
import com.assignment.pms.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner loadSampleData(CategoryRepository categories,
                                     ProductRepository products,
                                     InventoryRepository inventory) {
        return args -> {
            if (categories.count() == 0) {
                Category stationery = categories.save(new Category("Stationery"));
                Category electronics = categories.save(new Category("Electronics"));

                Product notebook = new Product();
                notebook.setName("Notebook");
                notebook.setDescription("A ruled notebook for everyday notes.");
                notebook.setPrice(new BigDecimal("75.00"));
                notebook.setEnabled(true);
                notebook.setCategory(stationery);
                notebook = products.save(notebook);

                Product pen = new Product();
                pen.setName("Blue Pen");
                pen.setDescription("Smooth blue ball pen.");
                pen.setPrice(new BigDecimal("15.00"));
                pen.setEnabled(true);
                pen.setCategory(stationery);
                pen = products.save(pen);

                Product mouse = new Product();
                mouse.setName("Wireless Mouse");
                mouse.setDescription("Basic wireless computer mouse.");
                mouse.setPrice(new BigDecimal("499.00"));
                mouse.setEnabled(true);
                mouse.setCategory(electronics);
                mouse = products.save(mouse);

                Inventory notebookStock = new Inventory();
                notebookStock.setProduct(notebook);
                notebookStock.setQuantity(25);
                inventory.save(notebookStock);

                Inventory penStock = new Inventory();
                penStock.setProduct(pen);
                penStock.setQuantity(50);
                inventory.save(penStock);

                Inventory mouseStock = new Inventory();
                mouseStock.setProduct(mouse);
                mouseStock.setQuantity(10);
                inventory.save(mouseStock);
            }
        };
    }
}
