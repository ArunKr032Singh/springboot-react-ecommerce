/**
 * Created By Arun Singh
 * Date: 23-08-2025
 * Time: 01:00
 * Project Name: Embark-X
 */

package com.nontech.ecom.payloads.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    private Long productId;
    @NotBlank
    @Size(min = 3, message = "Product name must be at least 3 characters long")
    private String productName;
    private String image;

    @NotBlank
    @Size(min = 6, message = "Product description must be at least 3 characters long")
    private String description;
    private Integer quantity;
    private Double price;
    private Double discount;
    private Double specialPrice;

}
