/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejb;

import entity.Product;
import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author LENOVO
 */
@Local
public interface ProductBeanLocal {
    void addProduct(Product product);
    void updateProduct(Product product);
    List<Product> getAllProducts();
}
