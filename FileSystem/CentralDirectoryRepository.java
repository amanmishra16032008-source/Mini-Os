package FileSystem;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;

public class CentralDirectoryRepository
{
    public CentralDirectoryRepository() {};
    static int inum = 1;
    static Map<Integer , Map<String , Integer>> dirRepo = new HashMap<>();

    static Set<Integer> fileInodes = new HashSet<>();
    
    // inum = 1 is for the root directory

    //type 0 for file and 1 for directory

    //add a file or directory
    public static void add(String name , int type , String path)
    {
        int temp = inodeGen();
        int inode = find(path);
        if(inode == -1)
        {
            System.out.println("Error: No such file/directory exists");
            return;
        }
        Map<String , Integer> map = dirRepo.get(inode);
        if(type == 0)
        {
            map.put(name , temp);
            return;
        }
        Map<String , Integer> a = new HashMap<>();
        a.put("." , temp);
        a.put(".." , inode);
        dirRepo.get(inode).put(name , temp);
        dirRepo.put(temp , a);
        return;
    }

    //provides the inode of the end dir
    public static int find(String path)
    {
        List<String> temp = parser(path);
        if(temp.size() == 0) return -1;
        int n = temp.size();
        int pinode = 1;
        for(int i = 1 ; i < n ; i++)
        {
            String a = temp.get(i);
            Map<String , Integer> map = dirRepo.get(pinode);
            int q = map.get(a);
            if(dirRepo.containsKey(q)) pinode = q;
        }
        return pinode;
    }

    public static void delete(String path)
    {
        int temp = find(path);
        if(!dirRepo.containsKey(temp)) return;
        Map<String , Integer> map = dirRepo.get(temp);
        List<String> a = parser(path);
        String name = a.get(a.size() - 1);
        if(name.equals(".") || name.equals("..")) return;
        if(!dirRepo.containsKey(map.get(name))) map.remove(name);
        else
        {
            int inode = map.get("..");
            rRm(map);
            
            dirRepo.get(inode).remove(name);
            if(dirRepo.containsKey(temp)) dirRepo.remove(temp);
        }
        return;
        
    }

    private static void rRm(Map<String , Integer> map)
    {
        List<String> temp = new ArrayList<>(map.keySet());
        for(int i = 0 ; i < temp.size() ; i++)
        {
            String name = temp.get(i);
            int inode = map.get(name);
            if(name.equals(".") || name.equals(".."))
            {
                map.remove(temp.get(i));
                continue;
            }
            if(!dirRepo.containsKey(inode))
            {
                map.remove(name);
            }
            else
            {
                rRm(dirRepo.get(inode));
                dirRepo.remove(inode);
                map.remove(name);
            }
        }
        return;
    }


    private static List<String> parser(String path)
    {

        List<String> ans = new ArrayList<>();
        int n = path.length();
        if(n == 0 || path.charAt(0) != '/' || !syntaxChecker(path)) return ans;
        ans.add("/");
        int i = 0;
        int pinode = 1;
        while(i < n)
        {
            StringBuilder sb = new StringBuilder();
            if(path.charAt(i) == '/') i++;
            if(!dirRepo.containsKey(pinode)) return new ArrayList<>();
            Map<String , Integer> pwd = dirRepo.get(pinode);
            while(i < n && path.charAt(i) != '/')
            {
                sb.append(path.charAt(i));
                i++;
            }
            String temp = sb.toString();
            if(!pwd.containsKey(temp)) return new ArrayList<>();
            pinode = pwd.get(temp);
            ans.add(temp);
        }
        return ans;
    }

    private static boolean syntaxChecker(String path)
    {
        int n = path.length();
        for(int i = 1 ; i < n ; i++)
        {
            if(path.charAt(i) == '/' && path.charAt(i - 1) == '/') return false;
        }
        return true;
    }

    private static int inodeGen()
    {
        inum ++;
        return inum;
    }
}






