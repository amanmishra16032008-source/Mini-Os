import java.util.*;

public class CrePro {
    private static int pid = 0;
    static List<Integer> pidl = new ArrayList<>();
    public CrePro() {};
    public static Process new_process(String owner , Scanner sc)
    {
        int pid = gen_pid();
        System.out.println("Enter Process Name: ");
        String name = sc.nextLine();
        State s = State.ready;        
        int t = -1;
        while(t < 0)
        {
            System.out.println("Enter time: ");
            t = sc.nextInt();
        }
        
        Process p = new Process(pid , 0 , t , s , name , owner);
        ProcessHistory.proc_entry(p);
        pidl.add(pid);
        return p;
        
    }
    public static String getState(Process p)
    {
        switch(p.state)
        {
            case running:
                return "running";
            case ready:
                return "ready";
            case block:
                return "block";
            case terminated:
                return "terminated";
        }
        return "";
    }
    public static boolean possPid(String s)
    {
        boolean flag = true;
        for(int i = 0 ; i < s.length() ; i++)
        {
            if(s.charAt(i) < '0' || s.charAt(i) > '9') flag = false;
        }
        return flag;

    }
    private static int gen_pid()
    {
        return pid++;
    }
}