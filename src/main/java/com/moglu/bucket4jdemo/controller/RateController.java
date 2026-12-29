package com.moglu.bucket4jdemo.controller;

import com.moglu.bucket4jdemo.model.response.RateResponse;
import com.moglu.bucket4jdemo.service.RateService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rates")
public class RateController {

    private final RateService rateService;

    public RateController(RateService rateService) {
        this.rateService = rateService;
    }

    @GetMapping("/current")
    public RateResponse getCurrentRate() {
        return rateService.getCurrentRate();
    }
}
