
import java.util.*;

public class SICAssembler
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of lines: ");

        int n = sc.nextInt();
        sc.nextLine();

        String lines[] = new String[n];

        System.out.println("Enter assembly program:");

        for(int i = 0; i < n; i++)
        {
            lines[i] = sc.nextLine();
        }

        HashMap<String, String> symtab =
            new HashMap<>();

        String programName = "";

        int startAddr = 0;

        int locctr = 0;

        // Process START line
        String first[] = lines[0].split("\\s+");

        programName = first[0];

        startAddr =
            Integer.parseInt(first[2], 16);

        locctr = startAddr;

        // Process remaining lines
        for(int i = 1; i < n; i++)
        {
            String parts[] =
                lines[i].split("\\s+");

            // END statement
            if(parts[0].equals("END"))
            {
                break;
            }

            // Label present
            if(parts.length == 3)
            {
                String label = parts[0];

                symtab.put(
                    label,
                    Integer.toHexString(locctr)
                        .toUpperCase());
            }

            // Increase LOCCTR
            locctr += 3;
        }

        // Program length
        int programLength =
            locctr - startAddr;

        // Print Symbol Table
        System.out.println("\nSYMBOL TABLE");

        System.out.println(
            "Symbol\tAddress");

        for(String key : symtab.keySet())
        {
            System.out.println(
                key + "\t" +
                symtab.get(key));
        }

        // H Record
        System.out.println("\nH RECORD");

        System.out.println(
            "H^" +
            programName +
            "^" +
            String.format("%06X", startAddr) +
            "^" +
            String.format("%06X", programLength));

        // E Record
        System.out.println("\nE RECORD");

        System.out.println(
            "E^" +
            String.format("%06X", startAddr));
    }
}


