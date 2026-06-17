package com.entities.service;

import java.util.Scanner;


import com.entities.mainflow.User;
import com.entities.mainflow.Main;

public class UserService {
	static Scanner sc=new Scanner(System.in);
	public User createNewuser() {
		try {
			
            int userId = Main.userList.get(Main.userList.size() - 1).getUserId()+1;
            

            System.out.print(Main.c.GREEN_BOLD+"Enter User Name: "+Main.c.RESET);
            String userName = sc.nextLine();

            System.out.print(Main.c.GREEN_BOLD+"Enter Gmail email or 10-digit phone: "+Main.c.RESET);
            String userMail = sc.next().trim();
            if (!User.isValidContact(userMail)) {
                System.out.println(Main.c.BG_RED+"Please enter a valid Gmail email or a 10-digit phone number."+Main.c.RESET);
                sc.nextLine();
                return null;
            }

            System.out.print(Main.c.GREEN_BOLD+"Enter User Age: "+Main.c.RESET);
            int userAge = sc.nextInt();
            sc.nextLine();
                        //User users[]=new User[4];
            System.out.print(Main.c.GREEN_BOLD+"Enter Gender (M/F): "+Main.c.RESET);
            String genderInput = sc.nextLine();
            User.UserGender userGender =
                    User.UserGender.valueOf(genderInput.toUpperCase());

            System.out.print(Main.c.GREEN_BOLD+"Enter Password: ");
            String userPassword = sc.next();
            System.out.println(Main.c.BG_BLUE+"User Registered Successfully"+Main.c.RESET);
            
            return new User(
                    userId,
                    userName,
                    userMail,
                    userAge,
                    userGender,
                    userPassword
            );
		}catch(Exception e) {
			System.out.println("User Registration Failed");
            System.out.println(Main.c.BG_RED+"Reason: " + e+Main.c.RESET+"\nTry again");
            return null;
          
		}
		
	}
	public boolean userLogin() {
		
		System.out.print("Enter User Email: ");
        String userMail = sc.next();
        System.out.print("Enter Password: ");
        String userPassword = sc.next();
         
        for(User u:Main.userList) {
        	if(u.getUserMail().equals(userMail)&&u.getUserPassword().equals(userPassword)) {
        		Main.activeUser=u;
        		return true;
        	}
        }
        return false;
	}
	
}
