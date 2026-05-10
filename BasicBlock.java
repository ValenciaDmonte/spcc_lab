import java.util.*;
public class BasicBlock {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        HashSet<Integer>hs=new HashSet<>();
        System.out.println("Enter no. of statements: ");
        int n=sc.nextInt();
        sc.nextLine();
        String[]lines=new String[n];
        for(int i=0;i<n;i++)
        {
            lines[i]=sc.nextLine();
        }
        
        hs.add(1);
        for(int i=0;i<lines.length;i++)
        {
           if(lines[i].contains("goto"))
           {
              String[]part=lines[i].split("goto");
              int nextNum= Integer.parseInt(part[1].trim());
              hs.add(nextNum);
              if(i+2<=n)
              {
                hs.add(i+2);
              }
           }
        }

        ArrayList<Integer>leaders=new ArrayList<>(hs);
        Collections.sort(leaders);
        System.out.println("Number of basic blocks: "+leaders.size());
        for(int i=0;i<leaders.size()-1;i++)
        {
             System.out.println("Block: "+(i+1));
             for(int j=leaders.get(i);j<leaders.get(i+1);j++)
             {
                 System.out.println(j+". "+lines[j-1]);
             }
        }
         
        System.out.println("Block: "+leaders.size());
        for(int i=leaders.get(leaders.size()-1);i<=n;i++)
        {
            System.out.println(i+". "+lines[i-1]);
        }
    }
}
