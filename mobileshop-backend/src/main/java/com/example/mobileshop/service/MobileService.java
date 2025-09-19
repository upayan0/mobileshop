package com.example.mobileshop.service;

import com.example.mobileshop.dto.MobileDTO;
import com.example.mobileshop.dto.PurchaseRequest;
import com.example.mobileshop.entity.Mobile;
import com.example.mobileshop.exception.ResourceNotFoundException;
import com.example.mobileshop.repository.MobileRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class MobileService {
    private final MobileRepository repo;
    public MobileService(MobileRepository repo) {
        this.repo = repo;
    }
    // Get all mobiles
    public List<MobileDTO> getAllMobiles() {
        return repo.findAll()
                .stream()
                .map(m -> new MobileDTO(m.getId(), m.getBrand(),
                        m.getModel(), m.getPrice(), m.getStock()))
                .collect(Collectors.toList());
    }
    // Purchase mobile
    public String purchaseMobile(PurchaseRequest request) {
        Mobile mobile = repo.findById(request.getMobileId())
                .orElseThrow(() -> new
                        ResourceNotFoundException("Mobile not found"));
        if (mobile.getStock() < request.getQuantity()) {
            throw new IllegalArgumentException("Not enough stock available");
        }
        mobile.setStock(mobile.getStock() - request.getQuantity());
        repo.save(mobile);
        return "Purchase successful! " + request.getCustomerName() + " bought " + request.getQuantity() + " " + mobile.getModel();
    }
}