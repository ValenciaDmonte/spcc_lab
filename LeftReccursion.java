import java.util.*;
public class LeftReccursion {
    
    public static void main(String[]args)
    {
       Scanner sc=new Scanner(System.in);
       String grammar=sc.nextLine();
       String[]part=grammar.split("->");
       
       String[] rightSide=part[1].split("\\|");
       
       ArrayList<String>alpha=new ArrayList<>();
       ArrayList<String>beta=new ArrayList<>();
       for(int i=0;i<rightSide.length;i++)
       {
          if(rightSide[i].charAt(0)==part[0].charAt(0))
          {
             alpha.add(rightSide[i].substring(1));
          }
          else
          {
            beta.add(rightSide[i]);
          }
       }
        if(alpha.size()==0)
        {
            System.out.println(grammar);
            return;
        }
       String A="";
       for(int i=0;i<beta.size();i++)
       {
          A=beta.get(i)+part[0]+"'"+"|"+A;
       }
       String A_dash="";
       for(int i=0;i<alpha.size();i++)
       {
        A_dash=alpha.get(i)+part[0]+"'"+"|"+A_dash;
       }
       System.out.println(part[0]+"->"+A);
       System.out.println(part[0]+"'"+"->"+A_dash+"Eps");
    }
}
