package com.database;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.entities.mainflow.Bus;
import com.entities.mainflow.Place;
import com.entities.mainflow.User;

public class Database {
	public List<Bus> getBusList(){
        Bus bus1 = new Bus(1,"TS01AB1111",1,LocalDateTime.now().plusDays(1).withHour(6).withMinute(30).withSecond(0).withNano(0),Bus.BusType.SEATER);
        Bus bus2 = new Bus(2,"TS01AB2222",1,LocalDateTime.now().plusDays(2).withHour(9).withMinute(0).withSecond(0).withNano(0),Bus.BusType.SLEEPER);
        Bus bus3 = new Bus(3,"TS09CD3333",9,LocalDateTime.now().plusDays(1).withHour(7).withMinute(15).withSecond(0).withNano(0),Bus.BusType.SEATER);
        Bus bus4 = new Bus(4,"TS09CD4444",9,LocalDateTime.now().plusDays(2).withHour(20).withMinute(45).withSecond(0).withNano(0),Bus.BusType.SLEEPER);
        Bus bus5 = new Bus(5,"TS11EF5555",2,LocalDateTime.now().plusDays(1).withHour(8).withMinute(15).withSecond(0).withNano(0),Bus.BusType.SEATER);
        Bus bus6 = new Bus(6,"TS22GH6666",3,LocalDateTime.now().plusDays(2).withHour(10).withMinute(45).withSecond(0).withNano(0),Bus.BusType.SLEEPER);
        Bus bus7 = new Bus(7,"TS33IJ7777",4,LocalDateTime.now().plusDays(1).withHour(13).withMinute(0).withSecond(0).withNano(0),Bus.BusType.SEATER);
        Bus bus8 = new Bus(8,"TS44KL8888",5,LocalDateTime.now().plusDays(2).withHour(16).withMinute(30).withSecond(0).withNano(0),Bus.BusType.SLEEPER);
        Bus bus9 = new Bus(9,"TS55MN9999",2,LocalDateTime.now().plusDays(3).withHour(6).withMinute(0).withSecond(0).withNano(0),Bus.BusType.SEATER);
        Bus bus10 = new Bus(10,"TS66OP0000",3,LocalDateTime.now().plusDays(3).withHour(9).withMinute(30).withSecond(0).withNano(0),Bus.BusType.SLEEPER);
        Bus bus11 = new Bus(11,"TS77QR1111",4,LocalDateTime.now().plusDays(4).withHour(11).withMinute(45).withSecond(0).withNano(0),Bus.BusType.SEATER);
        Bus bus12 = new Bus(12,"TS88ST2222",5,LocalDateTime.now().plusDays(4).withHour(14).withMinute(15).withSecond(0).withNano(0),Bus.BusType.SLEEPER);
        Bus bus13 = new Bus(13,"TS99UV3333",6,LocalDateTime.now().plusDays(5).withHour(18).withMinute(0).withSecond(0).withNano(0),Bus.BusType.SEATER);
        Bus bus14 = new Bus(14,"TS00WX4444",7,LocalDateTime.now().plusDays(5).withHour(20).withMinute(30).withSecond(0).withNano(0),Bus.BusType.SLEEPER);
        return Arrays.asList(bus1,bus2,bus3,bus4,bus5,bus6,bus7,bus8,bus9,bus10,bus11,bus12,bus13,bus14);
	}
	public List<Place> getPlacesList(){
		Place p1=new Place("Adilabad", 1);
		Place p2=new Place("Nizamabad", 2);
        Place p3=new Place("Karimnagar", 3);
        Place p4=new Place("Warangal", 4);
        Place p5=new Place("Siddipet", 5);
        Place p6=new Place("Hyderabad", 6);
        Place p7=new Place("Nalgonda", 7);
        Place p8=new Place("Khammam", 8);
        Place p9=new Place("Mahabubnagar", 9);
    	return Arrays.asList(p1,p2,p3,p4,p5,p6,p7,p8,p9);
    }
	public  List<User> getUserList(){
		List<User> userList=new ArrayList<>();
		userList.add(new User(101, "Abhishek", "abc@gmail.com", 22, User.UserGender.M, "abc@123"));
        userList.add(new User(102, "Anjali Sharma", "anjali@gmail.com", 21, User.UserGender.F, "anj@456"));
        userList.add(new User(103, "Rahul Verma", "rahul@gmail.com", 24, User.UserGender.M, "rahul@789"));
        userList.add(new User(104, "Priya Singh", "priya@gmail.com", 23, User.UserGender.F, "priya@321"));
        userList.add(new User(105, "Amit Patel", "amit@gmail.com", 25, User.UserGender.M, "amit@654"));
		return userList;
	}

}
