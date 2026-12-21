package it.tommasofloro.resource_allocation_backend.exception;

public class FunctionNotFoundException extends RuntimeException {

    public FunctionNotFoundException(Long functionId) {
        this(String.valueOf(functionId));
    }

    public FunctionNotFoundException(String functionId) {
        super("Funzione non trovata con id: " + functionId);
    }
}
