public class Help {
    public Help() {};
    public static void help()
    {
        System.out.println("The help for mini-os: ");
        String kill = """
                        kill : To kill a process with a process id number pid
                        called as 'kill pid'
                    """;
        String crepro = """
                        crepro : To create a process
                        called as 'crepro'
                        Required info:
                        1. Process name : name of the process
                        2. Remaining Time : Time required to complete this process
                        
                    """;
        String help = """
                        help : To get the help or to know of all possible commands
                        called as 'help'
                    """;
        String block = """
                        block : To block a process with a process id number pid
                        called as 'block pid'

                        flags:
                        -u : for unblocking a process
                        -l : list all the blocked process
                    """;
        String ps = """
                        ps : To list all the  process on the system
                        called as 'ps'
                    """;
        System.out.printf("%s\n%s\n%s\n%s\n%s\n" , kill , crepro , help , block , ps);
        return;
    }
}
