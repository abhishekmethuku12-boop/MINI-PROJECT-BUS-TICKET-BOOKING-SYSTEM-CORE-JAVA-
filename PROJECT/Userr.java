package PROJECT;
public class Userr 
{
    private String Username;
    private String emailId;
    private long mobileNumber;
    private String passWord;
    private String gender;
    public enum gender{
        M,F
    }
    public Userr( String Username,String emailId,long mobileNumber,String gender,String passWord)
    {
        this.Username=Username;
        this.emailId=emailId;
        this.mobileNumber=mobileNumber;
        this.passWord=passWord;
        this.gender=gender;
    }
    public String getUsername() {
        return Username;
    }
    public String getPassword()
    {
        return passWord;
    }
     public String toString()
     {
        return "Username: "+Username+
        "  "+"EmailId: "+"MobileNumber: "+mobileNumber+"gender: "+gender+" "+"Password: "+passWord;
     }
		
}


