package com.productmanagement.exception;

public class ExpiredLicenseException extends BaseManagementException{
    public ExpiredLicenseException(String message){
        super(message);
    }
}
