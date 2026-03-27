package com.hibernate.crud.Exception;

public class DuplicateOwnerFoundException extends RuntimeException {
    public DuplicateOwnerFoundException(String message) {
        super(message);
    }

}
