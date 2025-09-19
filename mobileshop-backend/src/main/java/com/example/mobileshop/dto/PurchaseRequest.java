package com.example.mobileshop.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public class PurchaseRequest {
    @NotNull(message = "Mobile ID is required")
    private Long mobileId;
    @NotBlank(message = "Customer name is required")
    private String customerName;
    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;
    // Getters & Setters
    public Long getMobileId() { return mobileId; }
    public void setMobileId(Long mobileId) { this.mobileId = mobileId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) {
        this.customerName = customerName; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}