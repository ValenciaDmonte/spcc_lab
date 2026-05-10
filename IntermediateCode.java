
import java.util.*;

class TACGenerator
{
    static int tempCount = 1;

    static class Quadruple
    {
        String op, arg1, arg2, result;

        Quadruple(String op, String arg1, String arg2, String result)
        {
            this.op = op;
            this.arg1 = arg1;
            this.arg2 = arg2;
            this.result = result;
        }
    }

    public static int precedence(char ch)
    {
        if(ch == '=')
            return 1;

        if(ch == '+' || ch == '-')
            return 2;

        if(ch == '*' || ch == '/')
            return 3;

        return 0;
    }

    public static String infixToPostfix(String exp)
    {
        Stack<Character> st = new Stack<>();

        String postfix = "";

        for(int i = 0; i < exp.length(); i++)
        {
            char ch = exp.charAt(i);

            // Operand
            if(Character.isLetterOrDigit(ch))
            {
                postfix += ch;
            }

            // (
            else if(ch == '(')
            {
                st.push(ch);
            }

            // )
            else if(ch == ')')
            {
                while(!st.isEmpty() && st.peek() != '(')
                {
                    postfix += st.pop();
                }

                st.pop();
            }

            // Operator
            else
            {
                while(!st.isEmpty() &&
                      precedence(st.peek()) >= precedence(ch))
                {
                    postfix += st.pop();
                }

                st.push(ch);
            }
        }

        while(!st.isEmpty())
        {
            postfix += st.pop();
        }

        return postfix;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter infix expression: ");

        String infix = sc.nextLine();

        // Convert to postfix
        String postfix = infixToPostfix(infix);

        System.out.println("\nPostfix Expression: " + postfix);

        Stack<String> st = new Stack<>();

        ArrayList<Quadruple> quads = new ArrayList<>();

        // Generate TAC
        for(int i = 0; i < postfix.length(); i++)
        {
            char ch = postfix.charAt(i);

            // Operand
            if(Character.isLetterOrDigit(ch))
            {
                st.push(ch + "");
            }

            // Operator
            else
            {
                String op2 = st.pop();
                String op1 = st.pop();

                String temp = "T" + tempCount++;

                quads.add(new Quadruple(
                        ch + "",
                        op1,
                        op2,
                        temp));

                st.push(temp);
            }
        }

        // Print TAC
        System.out.println("\nThree Address Code:");

        for(Quadruple q : quads)
        {
            System.out.println(
                q.result + " = " +
                q.arg1 + " " +
                q.op + " " +
                q.arg2);
        }

        // Print Quadruples
        System.out.println("\nQuadruples:");

        System.out.println("Op\tArg1\tArg2\tResult");

        for(Quadruple q : quads)
        {
            System.out.println(
                q.op + "\t" +
                q.arg1 + "\t" +
                q.arg2 + "\t" +
                q.result);
        }

        // Print Triples
        System.out.println("\nTriples:");

        System.out.println("Index\tOp\tArg1\tArg2");

        for(int i = 0; i < quads.size(); i++)
        {
            Quadruple q = quads.get(i);

            String a1 = q.arg1;
            String a2 = q.arg2;

            // Replace temporary variables with references
            if(a1.startsWith("T"))
            {
                int idx = Integer.parseInt(
                        a1.substring(1)) - 1;

                a1 = "(" + idx + ")";
            }

            if(a2.startsWith("T"))
            {
                int idx = Integer.parseInt(
                        a2.substring(1)) - 1;

                a2 = "(" + idx + ")";
            }

            System.out.println(
                i + "\t" +
                q.op + "\t" +
                a1 + "\t" +
                a2);
        }
    }
}

