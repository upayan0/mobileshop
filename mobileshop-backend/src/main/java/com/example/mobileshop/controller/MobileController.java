package com.example.mobileshop.controller;

import com.example.mobileshop.dto.MobileDTO;
import com.example.mobileshop.dto.PurchaseRequest;
import com.example.mobileshop.service.MobileService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/mobiles")
@CrossOrigin(origins = "http://localhost:3000")
public class MobileController {
    private final MobileService service;
    public MobileController(MobileService service) {
        this.service = service;
    }
    @GetMapping
    public List<MobileDTO> getMobiles() {
        return service.getAllMobiles();
    }
    @PostMapping("/purchase")
    public String purchaseMobile(@Valid @RequestBody PurchaseRequest
                                         request) {
        return service.purchaseMobile(request);
    }
}