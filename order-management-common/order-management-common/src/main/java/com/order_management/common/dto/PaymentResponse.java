package com.order_management.common.dto;

public class PaymentResponse {

    private Long id;
    private Double amount;
    private String paymentStatus;
    public PaymentResponse() {
    }

    public PaymentResponse(Long id, Long productId, Double amount, String paymentStatus) {
        this.id = id;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
        
       
    }
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

}