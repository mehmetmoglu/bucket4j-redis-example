package com.moglu.bucket4jdemo.model.response;

public class ErrorResponse {
    private String errorKey;
    private String details;

    public ErrorResponse(String errorKey, String details) {
        this.errorKey = errorKey;
        this.details = details;
    }

    public String getErrorKey() {
        return errorKey;
    }

    public void setErrorKey(String errorKey) {
        this.errorKey = errorKey;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}
