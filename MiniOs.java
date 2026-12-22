import java.util.*;
public class MiniOs {
    static String user;
    public static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args)
    {
        System.out.println("--------------------------------Welcome to Mini-Os-------------------------------------");
        
        System.out.println("1.Write the commands below to operate\n2.to exit press q  or type exit and enter");
        
        System.out.print("Enter your name: ");
        user = sc.nextLine();
        orcha orc = new orcha();
        while(true)
        {
            System.out.print("Mini-Os@" + user + "~ % ");
            String comm = sc.nextLine();
            if(comm.length() == 0) continue;
            if(comm.length() == 1 && comm.charAt(0) == 'q') break;
            if(comm.equals("exit")) break;
            Scheduler.schedule();
            orc.parse_comm(comm);
        }
        sc.close();
        System.out.println("Cleaning Services.....");
        System.out.println("Exiting");
    }
    public String getUser()
    {
        return user;
    }
}
