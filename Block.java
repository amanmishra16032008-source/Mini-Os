import java.util.*;
public class Block {
    static List<Process> blockedProcess = new ArrayList<>();
    static Set<String> Bflags = new HashSet<>();
    public Block()
    {
        Bflags.add("-u");
        Bflags.add("-l");
    }
    public static void block_pid(int pid)
    {
        Map<Integer , Process> map = ProcessHistory.history;
        if(!map.containsKey(pid))
        {
            System.out.println("PID error: no active process have pid : " + pid);
            return;
        }
        Process p = map.get(pid);
        if(p.state == State.block) return;
        ProcessHistory.updateStatusProcess(pid , 2);
        p.state = State.block;
        blockedProcess.add(p);
        return;
    }

    //flag for unblocking so adding the "-u" to the set
    public static void unBlock(int pid)
    {
        if(!ProcessHistory.history.containsKey(pid))
        {
            System.out.println("The Process with pid: " + pid + "does not exists");
            return;
        }
        Process p = ProcessHistory.history.get(pid);
        if(p.state != State.block)
        {
            System.out.println("The Process with pid: " + pid + "is not blocked");
            return;
        }
        for(int i = 0 ; i < blockedProcess.size() ; i++)
        {
            if(blockedProcess.get(i).pid == pid) blockedProcess.remove(blockedProcess.get(i));
        }
        p.state = State.ready;
        return;
    }

    //flag for listing all the blocked process so adding "-l" to the set
    public static void blockPL() 
    {
    String format = "%-11s %-14s %-15s %-18s %-24s %s%n";
    System.out.printf(format, "PID", "Name", "State", "CPU Time", "Remaining Time", "Owner");
    System.out.println("-----------------------------------------------------------------------------------------");

    for (Process p : blockedProcess) {
        int pid = p.pid;
        String name = p.name;
        String state = "Blocked"; 
        int ctime = p.cpuTime;
        int rtime = p.remainingTime;
        String owner = p.owner;
        System.out.printf(format, pid, name, state, ctime, rtime, owner);
    }
    }

    //@flagResolver
    public static void bfr(String s , int pid)
    {
        if(!Bflags.contains(s)) return;
        if(s.equals("-u"))
        {
            if(pid == -1)
            {
                System.out.println("Error: PID is not recongnizable");
                return;
            }
            unBlock(pid);
        }

        else if(s.equals("-l"))
        {
            blockPL();
        }
        return;




    }

    

    
}
