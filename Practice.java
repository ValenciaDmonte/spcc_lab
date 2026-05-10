import java.util.*;
public class Practice {
    
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of lines: ");
        int n=sc.nextInt();
        sc.nextLine();
        String[]code=new String[n];
        for(int i=0;i<n;i++)
        {
           code[i]=sc.nextLine();
        }
        
        HashMap<String,String>symtab=new HashMap<>();
        int locctr=0;
        int start=0;
        String programName="";
        String[]parts=code[0].split(" ");
        programName=parts[0];
        locctr=Integer.parseInt(parts[2].trim(), 16);
        start=locctr;
        for(int i=1;i<code.length;i++)
        {
          String[] part=code[i].split(" ");
          if(part.length==3)
            {
                String label=part[0];
                symtab.put(label,Integer.toHexString(locctr).toUpperCase());
            } 
            if(code[i].contains("END"))
            {
                break;
            }
            if(!code[i].contains("EQU"))
            {
              locctr+=3;
            }
        }

        System.out.println("Symbol Table");
        System.out.println("Symbol name \t  Value \t");
        for(String label: symtab.keySet())
        {
            System.out.println(
                label+"\t "+
                symtab.get(label)+"\t"
            );
        }
        int l=locctr-start;
        System.out.println("Header");
        System.out.println("H^"+programName+"^00"+Integer.toHexString(start).toUpperCase()+"^"+"0000"+Integer.toHexString(l).toUpperCase());
        System.out.println("E^"+"00"+Integer.toHexString(start).toUpperCase());
    }
}
