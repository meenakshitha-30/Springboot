package com.hibernate.crud.Exception;

public class OwnerNotFoundException extends RuntimeException {
    public OwnerNotFoundException(String message) {

        super(message);
    }
}
