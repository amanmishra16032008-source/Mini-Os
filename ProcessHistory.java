import java.util.*;
public class ProcessHistory {
    public ProcessHistory(){};
    static Map<Integer , Process> history = new HashMap<>();
    public static void proc_entry(Process p)
    {
        history.put(p.pid , p);
        return;
    }
    public static Process get_proc(int pid)
    {
        return history.get(pid);
    }
    public static void updateStatusProcess(int pid , int n)
    {
        Process p = history.get(pid);
        switch(n)
        {
            case 0:
                p.state = State.running;
                break;
            case 1:
                p.state = State.ready;
                break;
            case 2:
                p.state = State.block;
                break;
            case 3:
                p.state = State.terminated;
                break;
        }
    }

}
