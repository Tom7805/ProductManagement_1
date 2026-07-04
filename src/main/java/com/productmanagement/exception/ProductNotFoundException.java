package com.productmanagement.exception;

public class ProductNotFoundException extends BaseManagementException{
    public ProductNotFoundException(String message){
        super(message);
    }
}
