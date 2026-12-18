import java.util.*;
public class orcha {
    String comm;
    Map<String , Integer> map = new HashMap<>();
    public orcha() 
    {
        Block.Bflags.add("-u");
        Block.Bflags.add("-l");
        map.put("whoami" , 1);
        map.put("crepro" , 2);
        map.put("block" , 3);
        map.put("ps" , 4);
        map.put("kill" , 5);
        map.put("help" , 6);
    }
    public void parse_comm(String comm)
    {
        String user = MiniOs.user;
        List<String> work = crum(comm);
        if(!map.containsKey(work.get(0)))
            {
                System.out.println("Error occured: " + work.get(0) + " is not a command");
                return;
            }
        String category = work.get(0);
        
        int num = map.get(category);
        if(num == 1)
        {
            String ans;
            ans = whoami(user);
            System.out.println(ans);
            return;
        }
        if(num == 2)
        {
            Scanner sc = MiniOs.sc;
            Process p = CrePro.new_process(user , sc);
            System.out.println("Process created with pid: " + p.pid);
            
            return;
        }
        if(num == 3)
        {
            if(work.size() < 2 || work.size() > 3)
            {
                System.out.println("Error: command not recongnized");
                return;
            }
            if(!CrePro.possPid(work.get(work.size() - 1)))
            {

                Block.bfr(work.get(1) , -1);
                return;
            }
            if(!ProcessHistory.history.containsKey(Integer.parseInt(work.get(work.size() - 1))))
            {
                System.out.println("Error: PID not recongnizable");
                return;
            }
            Block.block_pid(Integer.parseInt(work.get(work.size() - 1)));
            Block.bfr(work.get(1),Integer.parseInt(work.get(work.size() - 1))) ;
            return;
        }
        if(num == 4)
        {
            Ps.ps();
        }
        if(num == 5)
        {
            if(work.size() != 2)
            {
                System.out.println("Error: command not recongnized");
                return;
            }
            if(!CrePro.possPid(work.get(1)))
            {
                System.out.println("Error: PID is not recongnizable");
                return;
            }
            if(!ProcessHistory.history.containsKey(Integer.parseInt(work.get(1))))
            {
                System.out.println("Error: PID not recongnizable");
                return;
            }
            Kill.killProcess(Integer.parseInt(work.get(1)));
            return;

        }
        if(num == 6)
        {
            if(work.size() != 1)
            {
                System.out.println("Error: command not recongnized");
                return;
            }
            Help.help();
            return;
        }


        
    }
    private List<String> crum(String comma)
    {
        int n = comma.length();
        List<String> stringarr = new ArrayList<>();
        int i = 0;
        while(i < n)
        {
            StringBuilder sb = new StringBuilder();
            if(comma.charAt(i) == ' ')
            {
                i++;
                continue;
            }
            while(i < n && comma.charAt(i) != ' ')
            {
                sb.append(comma.charAt(i));
                i++;
            }
            stringarr.add(sb.toString());
        }
        return stringarr;
    }
    private String whoami(String user)
    {
        return user;
    }
}
