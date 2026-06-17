package com.entities.service;


import com.entities.mainflow.Place;
import com.entities.mainflow.Main;

public class PlaceService {
	BusService bs;
	public PlaceService() {
		// TODO Auto-generated constructor stub
		bs=new BusService();
		
	}
	
	public Place getPlace(int id) {
		for(Place p:Main.placeList) {
			if(p.getPlaceId()==id) {
				return p;
			}
		}
		System.out.println("Place not found ");
		return null;
	}
	public void showPlaces(int n) {

		for(Place p:Main.db.getPlacesList()) {
			if(p.getPlaceId()!=n) {
				Main.format.printStringWithBorder(""+p.getPlaceId()+". "+p.getPlaceName());
				System.out.println();
			}
		}
		Main.format.printLineWithPlus();
	}
	public int getBoardingPlace() {

	    while (true) {
	        try {
	            int n = Main.sc.nextInt();
	     

	            if (n >= 1 && n <= 9) {
	                return n;
	            } else {
	                System.out.println("Incorrect selection try again");
	            }

	        } catch (Exception e) {
	            System.out.println("Invalid input, enter number only");
	            Main.sc.nextLine(); // clear buffer
	        }
	    }
	}
	public int getDestinationPlace(int num) {
		while (true) {
	        try {
	            int n = Main.sc.nextInt();
	     

	            if (n >= 1 && n <= 9&&n!=num) {
	                return n;
	            } else {
	                System.out.println("Incorrect selection try again");
	            }

	        } catch (Exception e) {
	            System.out.println("Invalid input, enter number only");
	            Main.sc.nextLine(); // clear buffer
	        }
	    }
	}

}