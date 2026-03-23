package com.kashif.ecommerce.exception;

public class NoStockException extends RuntimeException{
    public NoStockException(String message){
        super(message);
    }
}
