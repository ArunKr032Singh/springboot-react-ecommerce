/**
 * Created By Arun Singh
 * Date:23-08-2025
 * Time:22:49
 * Project Name:Embark-X
 */

package com.nontech.ecom.repositories;

import com.nontech.ecom.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {
    Category findByCategoryName(String categoryName);
}
