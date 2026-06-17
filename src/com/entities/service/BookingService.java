package com.entities.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.entities.mainflow.Bus;
import com.entities.mainflow.Main;
import com.entities.mainflow.Ticket;
import com.entities.mainflow.User;

public class BookingService {

    public int getSeatCount(int availableSeats) {
        while (true) {
            try {
                System.out.println("How many seats would you like to book?");
                int count = Main.sc.nextInt();
                if (count <= 0) {
                    System.out.println("Please enter a positive number");
                    continue;
                }
                if (count > availableSeats) {
                    System.out.println("Only " + availableSeats + " seats are available. Enter a smaller number.");
                    continue;
                }
                return count;
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                Main.sc.nextLine();
            }
        }
    }

    public List<Integer> selectSeats(List<Ticket> seats, int count) {
        Set<Integer> selected = new HashSet<>();
        while (selected.size() < count) {
            System.out.print("Enter seat number to book (" + (selected.size() + 1) + "/" + count + "): ");
            String input = Main.sc.next();
            try {
                int seatNo = Integer.parseInt(input);
                if (seatNo < 1 || seatNo > seats.size()) {
                    System.out.println("Seat number must be between 1 and " + seats.size());
                    continue;
                }
                if (!seats.get(seatNo - 1).isTicketStatus()) {
                    System.out.println("Seat " + seatNo + " is already booked.");
                    continue;
                }
                if (!selected.add(seatNo)) {
                    System.out.println("Seat " + seatNo + " is already selected.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid seat number.");
            }
        }
        return new ArrayList<>(selected);
    }

    public void recordBookedSeats(User user, int count) {
        user.addSeatsBooked(count);
    }
}
