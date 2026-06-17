package com.entities.options;

import java.util.List;

import com.entities.mainflow.Ticket;
import com.entities.mainflow.Main;

public class OptionFormat {
	public void printBusDriver(){
		System.out.println("+----------------------------------------------+");
		System.out.println("---+                                 +---+     |");
		System.out.println("   |           Driver---->           |   |     |");
		System.out.println("---+                                 +---+     |");
		System.out.println("+----------------------------------------------+");
		                                       
	}
	public void printTicketRow(List<Ticket> list,int start) {
		String[] r=new String[4];
		int idx=0;
		for(int i=start;i<start+4;i++) {
			if(list.get(i).getTicketSeatNo()<10) {
				r[idx]="0"+list.get(i).getTicketSeatNo();
			}else {
				r[idx]=""+list.get(i).getTicketSeatNo();
			}
			if(list.get(i).isTicketStatus()) {
				r[idx]=Main.c.BG_GREEN+r[idx]+Main.c.RESET;
			}else {
				r[idx]=Main.c.BG_RED+r[idx]+Main.c.RESET;
			}
			idx++;
		}
		System.out.println("|     +--+     +--+          +--+     +--+     |");
		System.out.println("|     |"+r[0]+"|     |"+r[1]+"|          |"+r[2]+"|     |"+r[3]+"|     |");
		System.out.println("|     +--+     +--+          +--+     +--+     |");
	}
	public void printTicketFormat(List<Ticket> list) {

		printBusDriver();
		for(int i=0;i<32;i+=4) {
			printTicketRow(list, i);
		}
		System.out.println("+----------------------------------------------+");
	
	}
	public void printStringWithFullBorder(String s) {
		printLineWithPlus();
		System.out.println();
		printStringWithBorder(s);
		System.out.println();
		printLineWithPlus();
	}
	public void printStringWithBorder(String s) {
	
		int initial=(Main.fl-s.length())/2;
		System.out.print("|");
		for(int i=0;i<initial;i++) {
			System.out.print(" ");
		}
		
		System.out.print(s);
		for(int i=0;i<Main.fl-(s.length()+initial+2);i++) {
			System.out.print(" ");
		}
		System.out.print("|");
	}
	public void printStringWithOutBorder(String s) {
		
		int initial=(Main.fl-s.length())/2;
		//System.out.print("|");
		for(int i=0;i<initial;i++) {
			System.out.print(" ");
		}
		
		System.out.print(s);
		for(int i=0;i<Main.fl-(s.length()+initial+2);i++) {
			System.out.print(" ");
		}
		//System.out.print("|");
	}
	public void printLineWithPlus() {
		int n=Main.fl;
		for(int i=0;i<n;i++) {
			if(i==0||i==n-1) {
				System.out.print("+");
			}else {
				System.out.print("-");
			}
		}
		
	}
	public  void printTicketDetails(Ticket t) {

	    System.out.println("\n=========== TICKET DETAILS ===========");

	    System.out.println("Ticket No       : " + t.getTicketNo());
	    System.out.println("Passenger Name  : " + t.getTicketHolderName());
	    System.out.println("Age / Gender    : " + t.getTicketHolderAge() + " / " + t.getTicketHolderGender());
	    System.out.println("Phone           : " + t.getTicketHolderPhone());
	
	    System.out.println("--------------------------------------");

	    System.out.println("Seat No         : " + t.getTicketSeatNo());
	    System.out.println("Journey Date    : " + t.getTicketJourneyDate());
	    System.out.println("Fare            : " + t.getTicketFare());
	    System.out.println("Status          : " + (t.isTicketStatus() ? "AVAILABLE" : "BOOKED"));

	    System.out.println("--------------------------------------");

	    System.out.println("Bus Info        : " + (t.getTicketBus() != null ? t.getTicketBus().getBusNumber() : "N/A"));
	    System.out.println("Source          : " + (t.getTicketSource() != null ? t.getTicketSource().getPlaceName() : "N/A"));
	    System.out.println("Destination     : " + (t.getTicketDestination() != null ? t.getTicketDestination().getPlaceName() : "N/A"));
	    System.out.println("Booked By User  : " + (t.getTicketUser() != null ? t.getTicketUser().getUserName() : "N/A"));

	    System.out.println("======================================\n");
	}

	
}