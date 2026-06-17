package PROJECT;


import com.service.UserService;

import PROJECT.Userr;
public class Ticket 
{
    private Userr ticketName;
   public void setTicketName(Userr object)
    {
        this.ticketName=object;
    }
   public String getticketname()
    {
        return "TicketHolderName: "+ticketName.getUsername();
    }
    public String toString()
    {
        return "TicketName: "+ticketName;
    }
    public static void main(String[] args) {
        Userr userobj=new Userr("Abhi","abhi@gmial",12345678l,"M","1234");
        Ticket ticketobject=new Ticket();

        ticketobject.setTicketName(userobj);
        System.out.println(ticketobject.getticketname());
        System.out.println(userobj);


    }
}
class A 
{
     Userr object=null;
    public User create()
    {
        System.out.println("Enter Name:");
        String name=sc.next();
        System.out.println("Enter Password:");
        String pass=sc.next();
        UserService object=new UserService(name,pass);
        return object;
    }
    void account(Userr o)
    {
          
    }

}