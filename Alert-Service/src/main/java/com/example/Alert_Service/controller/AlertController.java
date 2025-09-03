package com.example.Alert_Service.controller;

import com.example.Alert_Service.model.Alert;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/alerts")
public class AlertController {

    private final AlertController alertService;

    public AlertController(AlertController alertService) {
        this.alertService = alertService;
    }

    @GetMapping
    public List<Alert> getAlerts(){
        return alertService.getAlerts();
    }


}
