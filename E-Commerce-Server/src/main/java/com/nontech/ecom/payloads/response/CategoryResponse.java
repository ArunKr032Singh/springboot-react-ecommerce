/**
 * Created By Arun Singh
 * Date:24-08-2025
 * Time:19:40
 * Project Name:Embark-X
 */

package com.nontech.ecom.payloads.response;

import com.nontech.ecom.payloads.dtos.CategoryDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {
    private List<CategoryDTO> content;
    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElements;
    private Integer totalPages;
    private Boolean lastPage;


}
