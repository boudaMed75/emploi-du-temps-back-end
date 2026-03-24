
package com.lkns.care.rh.exception;

public class InternalServerError extends RuntimeException {
    public InternalServerError() {
        super("Erreur interne du serveur");
    }

    public InternalServerError(String message) {
        super(message);
    }

    public InternalServerError(String message, Throwable cause) {
        super(message, cause);
    }
}