package com.order_management.common.events;

public class PaymentSuccessEvent {

    private Long orderId;
    private Double amount;
    private String transactionId;
    
    public PaymentSuccessEvent() {
    }

    public PaymentSuccessEvent(Long orderId, Double amount, String transactionId) {
        this.orderId = orderId;
        this.amount = amount;
        this.transactionId=transactionId;
       
    }
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

}