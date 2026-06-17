package com.entities.service;

import com.entities.mainflow.User;
import com.entities.mainflow.Main;

public class PaymentService {

    

    // Main payment method
    public boolean pay(User user, double amount) {

        if (user.getUserBalance() >= amount) {

            user.setUserBalance(user.getUserBalance() - amount);

            System.out.println("Payment successful");
            System.out.println("Remaining Balance: " + user.getUserBalance());

            return true;
        }

        System.out.println("Insufficient balance in wallet.");
        System.out.print("Do you want to pay via wallet (PhonePe/GPay/Paytm)? (Y/N): ");
        String resp = Main.sc.next();
        if (!resp.equalsIgnoreCase("Y")) {
            System.out.println("Payment cancelled.");
            return false;
        }

        // simulate wallet payment without changing stored balance
        if (walletPay()) {
            Main.format.printStringWithFullBorder(Main.c.BG_GREEN + "Payment successful via wallet" + Main.c.RESET);
            return true;
        }

        System.out.println("Wallet payment failed.");
        return false;
    }

    // Simulated wallet payment UI (no balance changes)
    private boolean walletPay() {
        System.out.println("Select wallet for payment:");
        System.out.println("1. PhonePe");
        System.out.println("2. GPay");
        System.out.println("3. Paytm");
        System.out.print("Choice: ");
        String choice = Main.sc.next();

        String method;
        switch (choice) {
            case "1":
                method = "PhonePe";
                break;
            case "2":
                method = "GPay";
                break;
            case "3":
                method = "Paytm";
                break;
            default:
                System.out.println("Invalid option. Payment cancelled.");
                return false;
        }

        System.out.println("Processing payment via " + method + "...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }

        System.out.println("Payment successful from " + method + ".");
        return true;
    }

    private boolean isValidUpi(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        String trimmed = input.trim();
        return trimmed.matches("[0-9]{10}") || trimmed.matches("[A-Za-z0-9._%+-]+@[A-Za-z]{2,}");
    }
}