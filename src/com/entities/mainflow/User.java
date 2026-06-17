package com.entities.mainflow;

public class User {
	private int userId;
	private double userBalance=100;
    private String userName;
    private String userMail;
    private int userAge;
    private UserGender userGender;
    private String userPassword;
    private int seatsBooked = 0;
    public enum UserGender {
        M, F
    }
    
    public static boolean isValidContact(String contact) {
        if (contact == null || contact.trim().length() == 0) {
            return false;
        }
        String trimmed = contact.trim();
        if (trimmed.matches("[0-9]{10}")) {
            return true;
        }
        return trimmed.matches("[A-Za-z0-9._%+-]+@gmail\\.com");
    }
    
    public int getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(int seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public void addSeatsBooked(int count) {
        this.seatsBooked += count;
    }
    
	public User(int userId, String userName, String userMail, int userAge, UserGender userGender, String userPassword) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.userMail = userMail;
		this.userAge = userAge;
		this.userGender = userGender;
		this.userPassword = userPassword;
	}
	
	public User() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "User [ userName=" + userName + ", userMail=" + userMail + "]";
	}

	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserMail() {
		return userMail;
	}
	public void setUserMail(String userMail) {
		this.userMail = userMail;
	}
	public int getUserAge() {
		return userAge;
	}
	public void setUserAge(int userAge) {
		this.userAge = userAge;
	}
	public UserGender getUserGender() {
		return userGender;
	}
	public void setUserGender(UserGender userGender) {
		this.userGender = userGender;
	}
	public String getUserPassword() {
		return userPassword;
	}
	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public double getUserBalance() {
		return userBalance;
	}

	public void setUserBalance(double userBalance) {
		this.userBalance = userBalance;
	}
	
    
    
}
