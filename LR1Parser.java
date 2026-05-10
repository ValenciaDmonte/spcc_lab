
import java.util.*;

public class LR1Parser
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // ACTION TABLE
        Map<String, String> action = new HashMap<>();
        
        action.put("0,c", "s3");
        action.put("0,d", "s4");

        action.put("2,c", "s3");
        action.put("2,d", "s4");

        action.put("3,c", "s3");
        action.put("3,d", "s4");

        action.put("4,c", "r3");
        action.put("4,d", "r3");
        action.put("4,$", "r3");

        action.put("5,c", "r1");
        action.put("5,d", "r1");
        action.put("5,$", "r1");

        action.put("6,c", "r2");
        action.put("6,d", "r2");
        action.put("6,$", "r2");

        action.put("1,$", "acc");

        // GOTO TABLE
        Map<String, Integer> goTo = new HashMap<>();

        goTo.put("0,S", 1);
        goTo.put("0,C", 2);

        goTo.put("2,C", 5);

        goTo.put("3,C", 6);

        // Productions
        String productions[] = {
            "",
            "S->CC",
            "C->cC",
            "C->d"
        };

        System.out.print("Enter input string: ");
        String input = sc.nextLine() + "$";

        Stack<Integer> stack = new Stack<>();

        stack.push(0);

        int i = 0;

        while(true)
        {
            int state = stack.peek();

            char current = input.charAt(i);

            System.out.println("Stack: " + stack + " Input: " + input.substring(i));

            String act = action.get(state + "," + current);

            if(act == null)
            {
                System.out.println("REJECTED");
                return;
            }

            // ACCEPT
            if(act.equals("acc"))
            {
                System.out.println("ACCEPTED");
                return;
            }

            // SHIFT
            else if(act.charAt(0) == 's')
            {
                int nextState = Integer.parseInt(act.substring(1));

                stack.push(nextState);

                i++;
            }

            // REDUCE
            else if(act.charAt(0) == 'r')
            {
                int ruleNo = Integer.parseInt(act.substring(1));

                String prod = productions[ruleNo];

                char lhs = prod.charAt(0);

                String rhs = prod.substring(3);

                // Pop RHS length states
                for(int j = 0; j < rhs.length(); j++)
                {
                    stack.pop();
                }

                int topState = stack.peek();

                int gotoState = goTo.get(topState + "," + lhs);

                stack.push(gotoState);

                System.out.println("Reduced using: " + prod);
            }
        }
    }
}

