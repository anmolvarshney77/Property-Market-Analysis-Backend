package com.housing.analysis.exception;

public class MlModelUnavailableException extends RuntimeException {
    public MlModelUnavailableException(String message) {
        super(message);
    }

    public MlModelUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
