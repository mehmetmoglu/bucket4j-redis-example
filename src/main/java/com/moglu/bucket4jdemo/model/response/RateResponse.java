package com.moglu.bucket4jdemo.model.response;

public class RateResponse {
    private String type;
    private Double value;

    public RateResponse(String type, Double value) {
        this.type = type;
        this.value = value;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }
}
