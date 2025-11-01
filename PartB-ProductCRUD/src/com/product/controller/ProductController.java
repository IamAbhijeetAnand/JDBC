
package com.product.controller;

import com.product.dao.ProductDAO;
import com.product.model.Product;
import java.util.*;

public class ProductController {

    ProductDAO dao = new ProductDAO();
    Scanner sc = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("\n1. Add Product  2. View Products  3. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter price: ");
                double price = sc.nextDouble();
                dao.addProduct(new Product(0, name, price));
            } else if (choice == 2) {
                dao.getAllProducts().forEach(p ->
                    System.out.println(p.getId() + " " + p.getName() + " " + p.getPrice()));
            } else break;
        }
    }
}
