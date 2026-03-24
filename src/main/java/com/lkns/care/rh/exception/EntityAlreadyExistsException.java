package com.lkns.care.rh.exception;


public class EntityAlreadyExistsException extends RuntimeException {
    public EntityAlreadyExistsException() {
        super("L'entité existe déjà");
    }

    public EntityAlreadyExistsException(String message) {
        super(message);
    }

    public EntityAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}