package com.entities.mainflow;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


import com.database.Database;
import com.entities.mainflow.Bus;
import com.entities.mainflow.Place;
import com.entities.mainflow.Ticket;
import com.entities.mainflow.User;
import com.entities.options.Colour;
import com.entities.options.OptionFormat;
import com.entities.service.BookingService;
import com.entities.service.BusService;
import com.entities.service.PaymentService;
import com.entities.service.PlaceService;
import com.entities.service.TicketService;
import com.entities.service.UserService;

public class Main {

	static boolean userActive=false;
	public static User activeUser;
	public static Scanner sc = new Scanner(System.in);
	public static OptionFormat format=new OptionFormat();
	public static int fl=100;
	public static Database db=new Database();
	public static List<User> userList=db.getUserList();
	public static List<Ticket> ticketList=new ArrayList<Ticket>();
	public static List<Bus> busList=db.getBusList();
	public static List<Place> placeList=db.getPlacesList();
	public static Colour c=new Colour();
	public static int baseAmt=150;
	public static void main(String[] args) {
		//Services
		UserService userService=new UserService();
		PlaceService ps=new PlaceService();
		BusService bs=new BusService();
		BookingService bookingService=new BookingService();
		TicketService ts=new TicketService();
		PaymentService pay=new PaymentService();
        int choice=-1;
        boolean status=true;

        while (status) 
		{
            format.printLineWithPlus();
        	System.out.println();
        	System.out.print("|"+c.GREEN_BOLD);
        	format.printStringWithOutBorder("CV BUS TRAVELS TICKET BOOKING SYSTEM");
        	System.out.print(c.RESET+"|");
        	System.out.println();
            format.printLineWithPlus();
            System.out.println();
            System.out.println();
            System.out.println();
            if(!userActive) 
			{
            	format.printLineWithPlus();
            	System.out.println();
            	format.printStringWithBorder("+----------------------+ +----------------+");
                System.out.println();
                format.printStringWithBorder("| 1. User Registration | | 2. User Login  |");
                System.out.println();
                format.printStringWithBorder("+----------------------+ +----------------+");
                System.out.println();
                format.printStringWithBorder("| 3. Search Buses      | | 4. Exit        |");
                System.out.println();
                format.printStringWithBorder("+----------------------+ +----------------+");
                System.out.println();
                
                format.printLineWithPlus();
                System.out.println();
                System.out.print("Enter your choice: -->");
                System.out.println();
                
                	try {
                    	choice=sc.nextInt();
    				} catch (Exception e) {
    					System.out.println(c.BG_RED+"Reason"+e+c.RESET);
    					sc.nextLine();   // ✅ clears wrong string input
    				    choice = -1;     // optional safe value
    				    continue;        // go to next loop iteration
    				}
            
                switch (choice)
				{
                  case 1:
                	System.out.println(c.BG_BLUE+"Welcome to New User Registration"+c.RESET);
                    User u=userService.createNewuser();
					
                    if(u!=null) {
                    	userList.add(u);
						
					}else {
						System.out.println(c.BG_RED+"User Registration Failed"+c.RESET);
					}
					break;

                  case 2:
                	System.out.println(c.BG_BLUE+"Welcome to User Login"+c.RESET);
                	if(userService.userLogin()) {
                		userActive=true;
                	}else {
                		System.out.println("Login failed......\n Try again.......");
                		activeUser=null;
                		userActive=false;
                	}
                    break;

                 case 3:
                    System.out.println(c.BG_BLUE+"Search Buses Selected"+c.RESET);
                    Main.format.printStringWithFullBorder("Select your Boarding stop:");
             		System.out.println();
             		
             		ps.showPlaces(0);
             		
             		System.out.println();
             		int a;
             		try {
                    	a=sc.nextInt();
    				} catch (Exception e) {
    					System.out.println(c.BG_RED+"Reason"+e+c.RESET);
    					sc.nextLine();   // ✅ clears wrong string input
    				    choice = -1;     // optional safe value
    				    continue;        // go to next loop iteration
    					
    				}
             		
             		Main.format.printStringWithFullBorder("Select your Destination stop:");
             		System.out.println();
             	
             		
             		ps.showPlaces(a);
             		
             		System.out.println();
             		int b;
             		try {
                    	b=sc.nextInt();
    				} catch (Exception e) {
    					System.out.println(c.BG_RED+"Reason"+e+c.RESET);
    					sc.nextLine();   // ✅ clears wrong string input
    				    choice = -1;     // optional safe value
    				    continue;        // go to next loop iteration
    					
    				}
             		int amt=baseAmt+(Math.abs(a-b)*100);
                     bs.searchBuses(a,b);
                     format.printStringWithFullBorder("The Fare for your journey is:--->"+c.RED_BOLD+amt+c.RESET);
                     System.out.println();
                    
            		Main.format.printStringWithFullBorder("Select bus index to view available seats: ");
            		System.out.println();
             		
             		Bus bus=bs.getBus(busList);
             		if(bus==null) {
             			break;
             		}
             		format.printTicketFormat(bus.getBusSeatsList());
             		System.out.println();
             		System.out.print(c.RED_BOLD);
            		System.out.print("To Book tickets you should login first");
            		System.out.println(c.RESET);
            		choice=-1;
                 
                    break;
                  
                 case 4:
                    System.out.println(c.BG_BLUE+"Thank you for using Bus Booking App"+c.RESET);
                    status=false;
                    break;
                 default:
                	System.out.println(c.RED_BOLD+"Select Correct Option"+c.RESET);
                	break;
              
                }
                
            }
			else {
            	System.out.println();
            	format.printStringWithOutBorder(c.BG_YELLOW+c.BLUE+"Active User:"+c.RESET+c.GREEN_BOLD+Main.activeUser.getUserName()+c.RESET);
            	//System.out.println("Active user:----> "+Main.activeUser.getUserName());
            	System.out.println();
            	format.printLineWithPlus();
            	System.out.println();
            	format.printStringWithBorder("+--------------------+ +---------------------+");
            	System.out.println();
            	format.printStringWithBorder("| 1. Book Ticket     | | 2. View My Bookings |");
            	System.out.println();
            	format.printStringWithBorder("+--------------------+ +---------------------+");
            	System.out.println();
            	format.printStringWithBorder("| 3. Cancel Ticket   | | 4. Logout           |");
            	System.out.println();
            	format.printStringWithBorder("+--------------------+ +---------------------+");
            	System.out.println();
            	format.printStringWithBorder("| 5. Exit            |                        ");
            	System.out.println();
            	format.printStringWithBorder("+--------------------+                        ");
            	System.out.println();
            	format.printLineWithPlus();
            	System.out.println();
                System.out.print("Enter your choice: ");
                try {
                	choice=sc.nextInt();
				} catch (Exception e) {
					System.out.println(c.BG_RED+"Reason"+e+c.RESET);
					sc.nextLine();   // ✅ clears wrong string input
				    choice = -1;     // optional safe value
				    continue;        // go to next loop iteration
					
				}
                switch(choice) {
                case 1:
                	 System.out.println("Book Ticket Selected");
                	 Main.format.printStringWithFullBorder("Select your Boarding stop:");
             		System.out.println();
             		
             		ps.showPlaces(0);
           		

             		int a=ps.getBoardingPlace();
             		Place p1=ps.getPlace(a);
             		Main.format.printStringWithFullBorder("Select your Destination stop:");
             		System.out.println();
             	
             		
             		ps.showPlaces(a);
             		
             		System.out.println();
             		int b=ps.getDestinationPlace(a);
             		Place p2=ps.getPlace(b);
             		int amt=baseAmt+(Math.abs(a-b)*100);
                     bs.searchBuses(a,b);
                     format.printStringWithFullBorder("The Fare for your journey is:--->"+amt);
                     System.out.println();
                     Main.format.printLineWithPlus();
             		System.out.println();
             		Main.format.printStringWithFullBorder("Select bus index to view available seats: ");
             		System.out.println();
             		
             		Bus bus=bs.getBus(busList);
             		if(bus==null) {
             			break;
             		}
             		format.printTicketFormat(bus.getBusSeatsList());
             		//bs.getSeats(bus);
             		List<Ticket> list=bus.getBusSeatsList();
             		int seatCount = bookingService.getSeatCount((int) list.stream().filter(Ticket::isTicketStatus).count());
             		List<Integer> selectedSeats = bookingService.selectSeats(list, seatCount);
             		double totalAmt = amt * seatCount;
             		System.out.println("Selected seats: " + selectedSeats);
             		System.out.println("Total fare: " + totalAmt);
             		System.out.println(c.BG_YELLOW+"Do you want to continue With booking(Y/N)...?"+c.RESET);
             		
             		System.out.println();
             		System.out.print(c.BG_GREEN+"Y-Yes"+c.RESET+"           "+c.BG_RED+"N-No"+c.RESET);
             		System.out.println();
             		String k=sc.next();
             		if(k.toUpperCase().equals("N")) {
             			break;
             		}
             			
             		List<Ticket> bookedTickets = new java.util.ArrayList<>();
             		for (int seatNo : selectedSeats) {
             			Ticket selected = ts.getTicket(bus, seatNo);
             			Ticket tkt = ts.getTicketDetails(selected);
             			tkt.setTicketUser(activeUser);
             			tkt.setTicketFare(amt);
             			tkt.setTicketStatus(false);
             			tkt.setTicketSource(p1);
             			tkt.setTicketDestination(p2);
             			tkt.setTicketJourneyDate(bus.getBusStartTime().toLocalDate());
             			tkt.setTicketNo("A123");///Random ticket number
             			tkt.setTicketBus(bus);
             			bookedTickets.add(tkt);
             		}
             		format.printStringWithFullBorder("Booking Summary");
             		for (Ticket tkt : bookedTickets) {
             			format.printTicketDetails(tkt);
             		}
             		System.out.println("Continue With the payment.....(Y/N)?");
             		if(sc.next().toUpperCase().equals("Y")) {
             			if(pay.pay(activeUser, totalAmt)) {//if payment successful
             				for (Ticket tkt : bookedTickets) {
             					ts.addTicketToBus(tkt);
             					ts.addTicketToList(tkt);
             				}
             				bookingService.recordBookedSeats(activeUser, seatCount);
             			}
             		}
             			
             			
             		
             		
                    break;

                case 2:
                    System.out.println("View My Bookings Selected");
					List<Ticket> myTicketsView = new ArrayList<>();
					for (Ticket t : ticketList) {
						if (t.getTicketUser() != null && t.getTicketUser().getUserId() == activeUser.getUserId()) {
							myTicketsView.add(t);
						}
					}
					if (myTicketsView.isEmpty()) {
						System.out.println("No BOOKING AVAILABLE");
					} else {
						for (Ticket t : myTicketsView) {
							format.printTicketDetails(t);
							System.out.println();
						}
					}
            		
                    break;

                case 3:
                    System.out.println("Cancel Ticket Selected");
                    List<Ticket> myTickets = new ArrayList<>();
                    for (Ticket t : ticketList) {
                        if (t.getTicketUser() != null && t.getTicketUser().getUserId() == activeUser.getUserId() && !t.isTicketStatus()) {
                            myTickets.add(t);
                        }
                    }
                    if (myTickets.isEmpty()) {
                        System.out.println("No active bookings found to cancel.");
                        break;
                    }
                    System.out.println("Select a ticket to cancel:");
                    for (int i = 0; i < myTickets.size(); i++) {
                        Ticket t = myTickets.get(i);
                        System.out.println((i + 1) + ". Ticket No: " + t.getTicketNo() + " | Seat: " + t.getTicketSeatNo() + " | Bus: " + t.getTicketBus().getBusNumber() + " | Fare: " + t.getTicketFare());
                    }
                    int cancelIndex = -1;
                    try {
                        cancelIndex = sc.nextInt() - 1;
                    } catch (Exception e) {
                        System.out.println("Invalid selection.");
                        sc.nextLine();
                        break;
                    }
                    if (cancelIndex < 0 || cancelIndex >= myTickets.size()) {
                        System.out.println("Invalid ticket selection.");
                        break;
                    }
                    Ticket cancelTicket = myTickets.get(cancelIndex);
                    if (ts.cancelTicket(cancelTicket)) {
                        activeUser.addSeatsBooked(-1);
                        System.out.println("Your ticket has been cancelled. The refund will be credited after some time.");
                    } else {
                        System.out.println("Unable to cancel the selected ticket.");
                    }
                    break;
                
                case 4:
                    userActive=false;
                    activeUser=null;
                    System.out.println("Logout Successful");
                    break;

                case 5:
                    System.out.println("Thank you for using Bus Booking App");
                    status=false;
                    break;
                default:
                	System.out.println(c.RED_BOLD+"Select Correct Option"+c.RESET);
                	break;
                }
                
            }

        }
        System.out.println("Relaunch application to use........");
        
        
        
        
	}


	

}
