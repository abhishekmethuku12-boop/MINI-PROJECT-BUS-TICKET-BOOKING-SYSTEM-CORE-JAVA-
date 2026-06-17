package com.entities.mainflow;

import java.time.LocalDate;

public class Ticket {
	
	private String ticketHolderName;
	private int ticketHolderAge;
	public  enum ticketHolderGender {
        M, F
    }
	private ticketHolderGender ticketHolderGender;
	private String ticketHolderPhone;
	
	
	private User ticketUser;
	private LocalDate ticketJourneyDate;
	private int ticketSeatNo;
	private boolean ticketStatus=true;
	private String ticketNo;
	
	private int ticketFare;
	
	
	private Bus ticketBus;
	private Place ticketSource;
	private Place ticketDestination;
	
	
	
	public int getTicketSeatNo() {
		return ticketSeatNo;
	}
	public void setTicketSeatNo(int ticketSeatNo) {
		this.ticketSeatNo = ticketSeatNo;
	}
	public String getTicketNo() {
		return ticketNo;
	}
	public void setTicketNo(String ticketNo) {
		this.ticketNo = ticketNo;
	}
	public LocalDate getTicketJourneyDate() {
		return ticketJourneyDate;
	}
	public void setTicketJourneyDate(LocalDate ticketJourneyDate) {
		this.ticketJourneyDate = ticketJourneyDate;
	}
	public int getTicketFare() {
		return ticketFare;
	}
	public void setTicketFare(int ticketFare) {
		this.ticketFare = ticketFare;
	}
	public String getTicketHolderName() {
		return ticketHolderName;
	}
	public void setTicketHolderName(String ticketHolderName) {
		this.ticketHolderName = ticketHolderName;
	}
	public int getTicketHolderAge() {
		return ticketHolderAge;
	}
	public void setTicketHolderAge(int ticketHolderAge) {
		this.ticketHolderAge = ticketHolderAge;
	}
	public Bus getTicketBus() {
		return ticketBus;
	}
	public void setTicketBus(Bus ticketBus) {
		this.ticketBus = ticketBus;
	}
	public Place getTicketSource() {
		return ticketSource;
	}
	public void setTicketSource(Place ticketSource) {
		this.ticketSource = ticketSource;
	}
	public Place getTicketDestination() {
		return ticketDestination;
	}
	public void setTicketDestination(Place ticketDestination) {
		this.ticketDestination = ticketDestination;
	}
	public String getTicketHolderPhone() {
		return ticketHolderPhone;
	}
	public void setTicketHolderPhone(String ticketHolderPhone) {
		this.ticketHolderPhone = ticketHolderPhone;
	}
	public boolean isTicketStatus() {
		return ticketStatus;
	}
	public void setTicketStatus(boolean ticketStatus) {
		this.ticketStatus = ticketStatus;
	}
	
	
	public User getTicketUser() {
		return ticketUser;
	}
	public void setTicketUser(User ticketUser) {
		this.ticketUser = ticketUser;
	}
	public ticketHolderGender getTicketHolderGender() {
		return ticketHolderGender;
	}
	public void setTicketHolderGender(ticketHolderGender ticketHolderGender) {
		this.ticketHolderGender = ticketHolderGender;
	}
	public Ticket(String name,int age,Ticket.ticketHolderGender gender,String num) {
		this.ticketHolderName=name;
		this.ticketHolderAge=age;
	    this.ticketHolderGender=gender;
	    this.ticketHolderPhone=num;
	}
	public Ticket() {
		
	}
	@Override
	public String toString() {
		return "Ticket [ticketHolderName=" + ticketHolderName + ", ticketHolderAge=" + ticketHolderAge
				+ ", ticketHolderGender=" + ticketHolderGender + ", ticketHolderPhone=" + ticketHolderPhone
				+ ", ticketUser=" + ticketUser + ", ticketJourneyDate=" + ticketJourneyDate + ", ticketSeatNo="
				+ ticketSeatNo + ", ticketStatus=" + ticketStatus + ", ticketNo=" + ticketNo + ", ticketFare="
				+ ticketFare + ", ticketBus=" + ticketBus + ", ticketSource=" + ticketSource + ", ticketDestination="
				+ ticketDestination + "]";
	}
	
	
	
	
}
