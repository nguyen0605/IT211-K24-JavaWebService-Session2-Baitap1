package com.re.bt1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @GetMapping("/hot")
    public List<Product> getHotProducts() {
        return List.of(
                new Product("HP001", "Ao thun 'Code is Life'", 199_000),
                new Product("HP002", "Moc khoa 'Bug Free'", 99_000)
        );
    }

    public static class Product {
        private String id;
        private String name;
        private double price;

        public Product() {
        }

        public Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }
}
