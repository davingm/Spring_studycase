package com.kinna.demo.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String resourceName, Object value) {
        super(resourceName + " dengan identifier " + value + " tidak ditemukan");
    }
}
