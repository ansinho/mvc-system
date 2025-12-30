package com.anderson.mvc_system.modules.shared.exceptions;

public class ResourceNotFoundException extends ApplicationException {

    public ResourceNotFoundException(String message, Object id) {
        super(message + ". Identificador: " + id);
    }
}
