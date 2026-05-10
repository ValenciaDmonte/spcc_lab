
import java.util.*;

public class LL1Parser
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // Parsing Table
        Map<String, String> table = new HashMap<>();

        table.put("E,i", "TR");
        table.put("R,+", "+TR");
        table.put("R,$", "e");
        table.put("T,i", "i");

        // Input string
        System.out.print("Enter input string: ");
        String input = sc.nextLine() + "$";

        // Stack
        Stack<Character> stack = new Stack<>();

        stack.push('$');
        stack.push('E');

        int i = 0;

        while(!stack.isEmpty())
        {
            char top = stack.peek();
            char current = input.charAt(i);
            
            System.out.println("Stack: " + stack + " Input: " + input.substring(i));

            // If top is terminal
            if(top == current)
            {
                stack.pop();
                i++;
            }

            // If top is nonterminal
            else if(Character.isUpperCase(top))
            {
                String rule = table.get(top + "," + current);

                // No rule
                if(rule == null)
                {
                    System.out.println("REJECTED");
                    return;
                }

                stack.pop();

                // epsilon production
                if(!rule.equals("e"))
                {
                    // Push in reverse order
                    for(int j = rule.length() - 1; j >= 0; j--)
                    {
                        stack.push(rule.charAt(j));
                    }
                }
            }

            // Mismatch
            else
            {
                System.out.println("REJECTED");
                return;
            }
        }

        // Final check
        if(i == input.length())
        {
            System.out.println("ACCEPTED");
        }
        else
        {
            System.out.println("REJECTED");
        }
    }
}

