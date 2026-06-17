package com.entities.service;





import java.util.List;

import com.entities.mainflow.Bus;
import com.entities.mainflow.Ticket;
import com.entities.mainflow.Main;

public class BusService {
	public Bus getBusWithId(int id,List<Bus> busList) {
		for(Bus b:busList) {
			if(b.getBusId()==id) {
				return b;
			}
		}
		System.out.println("Select Bus Id not available");
		return null;
	}
	
	public void searchBuses(int a,int b) {
		Main.format.printStringWithFullBorder("Available Buses in your route:");
		System.out.println();
		Main.format.printStringWithBorder("ID  | Bus Number   | Type    | Start Time           | At your location");
		System.out.println();
		Main.format.printLineWithPlus();
		System.out.println();
		for(Bus bus:Main.busList) {
			boolean show = (a < b && bus.getBusStartIndex() == 1) || (a >= b && bus.getBusStartIndex() == 9);
			if(show) {
				String row = String.format("%-3d | %-12s | %-7s | %-19s | %-19s",
					bus.getBusId(),
					bus.getBusNumber(),
					bus.getBusType(),
					bus.getBusStartTime(),
					bus.getBusStartTime().plusMinutes((a-1)*30)
				);
				Main.format.printStringWithBorder(row);
				System.out.println();
			}
		}
		System.out.println();
		Main.format.printLineWithPlus();
		System.out.println();
	}
	public boolean checkSeatAvailability(List<Ticket> list,int seatNo) {
		// TODO Auto-generated method stub
		
		for(Ticket tkt:list) {
			if(tkt.getTicketSeatNo()==seatNo) {
				return tkt.isTicketStatus();
			}
		}
		System.out.println("Not Available");
		return false;
	}
	public int seatSelection(List<Ticket>list) {
		while(true) {
			try {
				System.out.println("Enter seat number:");
				int n=Main.sc.nextInt();
				if(checkSeatAvailability(list, n)) {
					System.out.println("Selected seat is available for Booking");
					return n;
				}else {
					System.out.println("Selected Seat Not available\nTry again....");
				}
				
			}catch (Exception e) {
				// TODO: handle exception
				System.out.println(e.getMessage()+"\n Try again");
				
			}
		}
		
		
		
	}

	public Bus getBus(List<Bus> busList) {
		while(true) {
			String s=Main.sc.next();
			if(s.equals("yes")) {
				return null;
			}else {
				int id=Integer.parseInt(s);
				for(Bus b:busList) {
					if(b.getBusId()==id) {
						return b;
					}
				}
				System.out.println("Select Bus Id not available\nEnter \"yes\" to exit or Try Again ");
				
			}
		}
		
	}
	
}