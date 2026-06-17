package com.entities.service;

import java.util.List;

import com.entities.mainflow.Bus;
import com.entities.mainflow.Ticket;
import com.entities.mainflow.Main;

public class TicketService {

	public void startBooking(Bus bus, int seatNo, int amt) {
		
		System.out.print("Booking process started");
	}

	public Ticket getTicketDetails(Ticket t) {
		while(true) {
			try {
				System.out.println("Enter Passenger Namee:");
				String name=Main.sc.next();
				System.out.println("Enter Passenger age:");
				int age=Main.sc.nextInt();
				System.out.print("Enter Gender (M/F): ");
		        String gender = Main.sc.next();
		        Ticket.ticketHolderGender passengerGender=
		        		Ticket.ticketHolderGender.valueOf(gender.toUpperCase());
		        System.out.println("Enter passenger Mobile number:");
		        String mobile=Main.sc.next();
		        t.setTicketHolderName(name);
		        t.setTicketHolderAge(age);
		        t.setTicketHolderGender(passengerGender);
		        t.setTicketHolderPhone(mobile);
				return t;
			}catch (Exception e) {
				System.out.print(e);
			}
		}
		
		// TODO Auto-generated method stub
		
	}

	public Ticket getTicket(Bus bus, int seatNo) {
	
		List<Ticket> seats=bus.getBusSeatsList();
		return seats.get(seatNo-1);
		
	}

	public void displayTicket(Ticket tkt) {
		System.out.println(tkt);
		
	}

	public void addTicketToBus(Ticket tkt) {
		for(Bus bus:Main.busList) {
			if(tkt.getTicketBus().getBusId()==bus.getBusId()) {
				bus.getBusSeatsList().set(tkt.getTicketSeatNo()-1, tkt);
				System.out.println("Ticket Successfully added to Bus");
				return;
			}
		}
		System.out.println("Ticket adding to bus Failed");
		
	}

	public void addTicketToList(Ticket tkt) {
		Main.ticketList.add(tkt);
		System.out.println("Ticket added to ticket list");
		
	}

	public boolean cancelTicket(Ticket tkt) {
		if (tkt == null) {
			return false;
		}
		tkt.setTicketStatus(true);
		tkt.setTicketUser(null);
		System.out.println("Ticket cancelled and seat released.");
		return true;
	}

}
