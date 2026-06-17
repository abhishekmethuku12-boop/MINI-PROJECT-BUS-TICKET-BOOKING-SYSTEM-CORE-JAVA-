package com.entities.mainflow;

import java.time.LocalDateTime;
import java.util.ArrayList;

import java.util.List;


public class Bus {

    private int busId;
    private String busNumber;
    private int busStartIndex;
    private LocalDateTime busStartTime;
    private List<Ticket> busSeatsList;
    private BusType busType;

    public enum BusType {
        SEATER, SLEEPER
}

	public int getBusId() {
		return busId;
	}

	public void setBusId(int busId) {
		this.busId = busId;
	}
    public String getBusNumber() {
		return busNumber;
	}

	public void setBusNumber(String busNumber) {
		this.busNumber = busNumber;
	}

	public int getBusStartIndex() {
		return busStartIndex;
	}

	public void setBusStartIndex(int busStartIndex) {
		this.busStartIndex = busStartIndex;
	}

	public LocalDateTime getBusStartTime() {
		return busStartTime;
	}

	public void setBusStartTime(LocalDateTime busStartTime) {
		this.busStartTime = busStartTime;
	}

	public List<Ticket> getBusSeatsList() {
		return busSeatsList;
	}

	public void setBusTicketList(List<Ticket> busTicketList) {
		this.busSeatsList = busTicketList;
}

	public BusType getBusType() {
		return busType;
	}

	public void setBusType(BusType busType) {
		this.busType = busType;
	}

	
	@Override
	public String toString() {
		return "Bus [busId=" + busId + ", busNumber=" + busNumber + ", busStartIndex=" + busStartIndex
				+ ", busStartTime=" + busStartTime + ", busType=" + busType + "]";
	}

	public Bus(int busId,
	           String busNumber,
	           int busStartIndex,
	           LocalDateTime busStartTime,
	           BusType busType) {

	    this.busId = busId;
	    this.busNumber = busNumber;
	    this.busStartIndex = busStartIndex;
	    this.busStartTime = busStartTime;
	    this.busType = busType;
	    this.busSeatsList = new ArrayList<>();

	    // initialize 32 tickets with seat numbers 1–32
	    for (int i = 1; i <= 32; i++) {
	        Ticket t = new Ticket();     // default constructor
	        t.setTicketSeatNo(i);        // set seat number
	        if(i%5==0) {
	        	t.setTicketStatus(false);
	        }
	        this.busSeatsList.add(t);
	    }
	}
	
    
    
}
