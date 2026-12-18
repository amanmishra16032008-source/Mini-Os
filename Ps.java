import java.util.*;
public class Ps {
    public Ps() {};
    public static void ps()
    {
        String format = "%-11s %-14s %-15s %-18s %-24s %s%n";
        System.out.printf(format, "PID", "Name", "State", "CPU Time", "Remaining Time", "Owner");            System.out.println("-----------------------------------------------------------------------------------------");
        List<Integer> temp = CrePro.pidl;
        for(int pid : temp)
        {

            if(ProcessHistory.history.get(pid).state == State.terminated) continue;
            Process p = ProcessHistory.history.get(pid);
            //int pid = p.pid;
            String name = p.name;
            String state = CrePro.getState(p); 
            int ctime = p.cpuTime;
            int rtime = p.remainingTime;
            String owner = p.owner;
            System.out.printf(format, pid, name, state, ctime, rtime, owner);
        }

    }
}
