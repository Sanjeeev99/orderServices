package com.order_management.common.events;

public class NotificationEvent {

    private Long orderId;
    private String message;
    
    public NotificationEvent() {
    }

    public NotificationEvent(Long orderId, String message) {
        this.orderId = orderId;
        this.message = message;
       
    }
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

}