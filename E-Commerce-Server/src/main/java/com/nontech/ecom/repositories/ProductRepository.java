/**
 * Created By Arun Singh
 * Date:25-08-2025
 * Time:09:21
 * Project Name:Embark-X
 */

package com.nontech.ecom.repositories;

import com.nontech.ecom.models.Category;
import com.nontech.ecom.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryOrderByPriceAsc(Category category);

    List<Product> findByProductNameLikeIgnoreCase(String keyword);
}
