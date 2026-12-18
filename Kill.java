import java.util.*;
public class Kill {
    public Kill() {};
    public static void killProcess(int pid)
    {
        Map<Integer , Process> map = ProcessHistory.history;
        if(!map.containsKey(pid))
        {
            System.out.println("The Process with pid: " + pid + " does not exists");
            return;
        }
        Process p = map.get(pid);
        if(p.state == State.terminated)
        {
            System.out.println("The proess with pid: " + pid + " is already terminated");
            return;
        }
        if(p.state == State.block)
        {
            System.out.println("The proess with pid: " + pid + " is blocked");
            return;
        }
        p.state = State.terminated;
        return;

    }
}
