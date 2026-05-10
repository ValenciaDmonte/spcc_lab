
import java.util.*;

class FirstSet
{
    static String productions[] = new String[10];
    static int n;

    static Set<Character> first = new HashSet<>();
    
    public static void findFirst(char c)
    {
        // If terminal
        if(!Character.isUpperCase(c))
        {
            first.add(c);
            return;
        }

        // Search productions of c
        for(int i = 0; i < n; i++)
        {
            if(productions[i].charAt(0) == c)
            {
                // RHS
                String rhs = productions[i].substring(3);

                // Split alternatives
                String[] alternatives = rhs.split("\\|");

                // Process each alternative
                for(int k = 0; k < alternatives.length; k++)
                {
                    String prod = alternatives[k];

                    // Check symbols left to right
                    for(int j = 0; j < prod.length(); j++)
                    {
                        char symbol = prod.charAt(j);

                        Set<Character> temp = new HashSet<>();

                        findFirstUtil(symbol, temp);

                        // Add everything except epsilon
                        for(char ch : temp)
                        {
                            if(ch != 'e')
                                first.add(ch);
                        }

                        // If epsilon not present, stop
                        if(!temp.contains('e'))
                        {
                            break;
                        }

                        // If reached last symbol and epsilon present
                        if(j == prod.length() - 1)
                        {
                            first.add('e');
                        }
                    }
                }
            }
        }
    }

    public static void findFirstUtil(char c, Set<Character> temp)
    {
        // Terminal
        if(!Character.isUpperCase(c))
        {
            temp.add(c);
            return;
        }

        // Search productions
        for(int i = 0; i < n; i++)
        {
            if(productions[i].charAt(0) == c)
            {
                String rhs = productions[i].substring(3);

                String[] alternatives = rhs.split("\\|");

                for(int k = 0; k < alternatives.length; k++)
                {
                    String prod = alternatives[k];

                    char firstChar = prod.charAt(0);

                    findFirstUtil(firstChar, temp);
                }
            }
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of productions: ");
        n = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter productions:");

        for(int i = 0; i < n; i++)
        {
            productions[i] = sc.nextLine();
        }

        System.out.print("Find FIRST of: ");
        char ch = sc.next().charAt(0);

        findFirst(ch);

        System.out.println("FIRST(" + ch + ") = " + first);
    }
}

