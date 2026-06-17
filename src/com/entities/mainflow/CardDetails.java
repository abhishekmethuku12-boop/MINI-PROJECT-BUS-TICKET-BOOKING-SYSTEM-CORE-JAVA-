package com.entities.mainflow;

public class CardDetails{

    private String cardNumber;
    private String cvv;
    private String expiry;
    private String otp;
	public CardDetails(String cardNumber, String cvv, String expiry) {
		super();
		this.cardNumber = cardNumber;
		this.cvv = cvv;
		this.expiry = expiry;
	}
	public String getCardNumber() {
		return cardNumber;
	}
	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}
	public String getCvv() {
		return cvv;
	}
	public void setCvv(String cvv) {
		this.cvv = cvv;
	}
	public String getExpiry() {
		return expiry;
	}
	public void setExpiry(String expiry) {
		this.expiry = expiry;
	}
	public String getOtp() {
		return otp;
	}
	public void setOtp(String otp) {
		this.otp = otp;
	}
	
    

    
}
