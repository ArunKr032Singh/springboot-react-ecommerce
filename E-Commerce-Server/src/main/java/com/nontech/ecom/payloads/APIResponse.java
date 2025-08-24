/**
 * Created By Arun Singh
 * Date:24-08-2025
 * Time:19:40
 * Project Name:Embark-X
 */

package com.nontech.ecom.payloads;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class APIResponse {
    private String message;
    private Boolean status;


}
