import java.util.Map;



public class Scheduler {
    public Scheduler() {}
    
    
    public static void schedule()
    {
        Map<Integer , Process> map = ProcessHistory.history;
        long curr = System.currentTimeMillis();
        int elapsed = (int)(curr - Clock.ptime);
        for(int i = 0 ; i < CrePro.pidl.size() ; i++)
        {
            if(elapsed <= 0 || i < 0) break;    
            Process p = map.get(CrePro.pidl.get(i));
            if(p.state != State.ready) continue;
            p.state = State.running;
            int t = p.remainingTime;
            if(t <= elapsed)
            {
               elapsed -= t;
               //map.remove(CrePro.pidl.get(i));
               p.state = State.terminated;
               CrePro.pidl.remove(i);
               i--;
            }
            else
            {
                t -= elapsed;
                p.cpuTime += elapsed;
                elapsed = 0;
                p.remainingTime = t;
                p.state = State.ready;
            }
        }
        Clock.ptime = curr;
        return;
    }
}
