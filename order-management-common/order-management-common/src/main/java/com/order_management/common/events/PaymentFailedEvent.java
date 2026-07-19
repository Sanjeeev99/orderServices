package com.order_management.common.events;

public class PaymentFailedEvent {

    private Long orderId;
    private String reason;
    private Long productId;
    public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	private Integer quantity;
    public PaymentFailedEvent() {
    }

    public PaymentFailedEvent(Long orderId, String reason, Long productId, Integer quantity) {
        this.orderId = orderId;
        this.reason = reason;
        this.productId = productId;
        this.quantity = quantity;
       
    }
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}

}