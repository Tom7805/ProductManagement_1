package com.productmanagement.exception;

public class BaseManagementException extends Exception{
    public BaseManagementException(String message){
        super(message);
    }
}
//Lớp cha của mọi lỗi hệ thống(kế thừa tứ lớp cơ sở Exception)