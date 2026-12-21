package com.GraphQlApi.GraphQlApi.helper;

public class Exception {
    public static RuntimeException ResourceNotFoundException(){
        return new RuntimeException("Resource Not Found Exception....");
    }
}
