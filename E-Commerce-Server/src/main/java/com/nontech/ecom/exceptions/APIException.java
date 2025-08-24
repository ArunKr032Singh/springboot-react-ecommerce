/**
 * Created By Arun Singh
 * Date:24-08-2025
 * Time:15:19
 * Project Name:Embark-X
 */

package com.nontech.ecom.exceptions;

public class APIException extends RuntimeException{
    private static final Long serialVersionUID = 1L;

    public APIException() {
    }

    public APIException(String message) {
        super(message);
    }
}
