
enum State{
    running, 
    ready,
    block,
    terminated
}

public class Process {
    int pid;
    String name;
    State state;
    int cpuTime;
    int remainingTime;
    String owner;
    public Process(){};
    public Process(int pid , int cpuTime , int remainingTime , State state , String name , String owner)
    {
        this.pid = pid;
        this.name = name;
        this.state = state;
        this.cpuTime = cpuTime;
        this.remainingTime = remainingTime;
        this.owner = owner;
    }
    public static int exec(Process p , int[] time)
    {
        switch(p.state){
            case block:
                return -1;
            case terminated:
                return -2;
            case running:
                return -3;
            case ready:
                p.state = State.running;
                if(p.remainingTime < 2)
                {
                    int temp = p.remainingTime;
                    p.remainingTime = 0;
                    p.cpuTime += temp;
                    time[0] += temp;
                }
                else
                {
                    p.remainingTime -= 2;
                    p.cpuTime += 2;
                    time[0] += 2;
                }
                break;

            }
        return 0;

    }

}

