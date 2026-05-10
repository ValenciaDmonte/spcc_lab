
import java.util.*;

class Follow
{
    static String productions[] = new String[10];
    static int n;

    static Set<Character> follow = new HashSet<>();

    // Simplified FIRST function
    public static Set<Character> first(char c)
    {
        Set<Character> firstSet = new HashSet<>();

        // terminal
        if(!Character.isUpperCase(c))
        {
            firstSet.add(c);
            return firstSet;
        }

        for(int i = 0; i < n; i++)
        {
            if(productions[i].charAt(0) == c)
            {
                String rhs = productions[i].substring(3);

                String[] alternatives = rhs.split("\\|");

                for(String prod : alternatives)
                {
                    char firstChar = prod.charAt(0);

                    if(!Character.isUpperCase(firstChar))
                    {
                        firstSet.add(firstChar);
                    }
                }
            }
        }

        return firstSet;
    }

    public static void findFollow(char c)
    {
        // Start symbol
        if(productions[0].charAt(0) == c)
        {
            follow.add('$');
        }

        for(int i = 0; i < n; i++)
        {
            String rhs = productions[i].substring(3);

            for(int j = 0; j < rhs.length(); j++)
            {
                if(rhs.charAt(j) == c)
                {
                    // If symbol exists after c
                    if(j + 1 < rhs.length())
                    {
                        char next = rhs.charAt(j + 1);

                        Set<Character> firstNext = first(next);

                        for(char ch : firstNext)
                        {
                            if(ch != 'e')
                                follow.add(ch);
                        }

                        // If epsilon in FIRST(next)
                        if(firstNext.contains('e'))
                        {
                            findFollow(productions[i].charAt(0));
                        }
                    }
                    else
                    {
                        // c is at end
                        if(productions[i].charAt(0) != c)
                        {
                            findFollow(productions[i].charAt(0));
                        }
                    }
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

        System.out.print("Find FOLLOW of: ");
        char ch = sc.next().charAt(0);

        findFollow(ch);
        
        System.out.println("FOLLOW(" + ch + ") = " + follow);
    }
}

