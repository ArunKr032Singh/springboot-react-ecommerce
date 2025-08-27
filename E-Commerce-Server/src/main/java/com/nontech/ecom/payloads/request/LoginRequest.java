/**
 * Created By Arun Singh
 * Date:01-07-2025
 * Time:08:45
 * Project Name:JwtSecurity
 */

package com.nontech.ecom.payloads.request;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LoginRequest {

    private String username;
    private String password;

}
