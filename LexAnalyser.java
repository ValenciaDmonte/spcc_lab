import java.util.*;
class DFA
{
  public static boolean inetgerR(String str)
  {
     for(int i=0;i<str.length();i++)
     {
        if(str.charAt(i)<'0' || str.charAt(i)>'9')
        {
             return false;
        }
     }
     return true;
  }

  public static boolean identifier(String str)
  {
    for(int i=0;i<str.length();i++)
    {
        if(i==0)
        {
          if(str.charAt(i)<'a' || str.charAt(i)>'z')
            {
                return false;
            }    
        }
        else
        {
            if((str.charAt(i)>='a' && str.charAt(i)<='z')||str.charAt(i)>='A' && str.charAt(i)<='Z'||(str.charAt(i)>='0' && str.charAt(i)<='9') || str.charAt(i)=='_')
            {

            }
            else
            {
               return false;
            }
        }
    }
    return true;
  } 

  public static boolean keyword(String str)
  {
    if(str.equals("for")||str.equals("if")||str.equals("else")||str.equals("while") || str.equals("int"))
    {
       return true; 
    }
    else
    {
        return false;
    }
  }
  
  public static boolean floating(String str)
  {
    int dec=0;
     for(int i=0;i<str.length();i++)
     {
        if(str.charAt(i)>='0' && str.charAt(i)<='9')
        {
          
        } 
        else
        {
            if(str.charAt(i)=='.')
            {
                if(dec==0)
                {
                    dec=1;
                }
                else
                {
                    return false;
                }
            }
            else
            {
                return false;
            }
        }
     }
     return true;
  }
  public static void main(String[] args)
  {
     Scanner sc=new Scanner(System.in);
     String code=sc.nextLine();
     String[]str=code.split(" ");
     for(int i=0;i<str.length;i++)
     {
        if(inetgerR(str[i]))
        {
            System.out.println("INTEGER: "+str[i]);
        }
        else
        {
            if(keyword(str[i]))
            {
                System.out.println("KEYWORD: "+str[i]);
            }
            else
            {
                if(identifier(str[i]))
                {
                    System.out.println("IDENTIFIER: "+str[i]);
                }
                else
                {
                    if(floating(str[i]))
                    {
                        System.out.println("FLOAT: "+str[i]);
                    }
                    else
                    {
                        System.out.println("INVALID: "+str[i]);
                    }
                }
            }
        }
     }
    
  }
}

