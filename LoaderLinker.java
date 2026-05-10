
import java.util.*;

class Symbol
{
    String name;
    int address;

    Symbol(String name, int address)
    {
        this.name = name;
        this.address = address;
    }
}

public class LoaderLinker
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print(
            "Enter number of lines: ");

        int n = sc.nextInt();

        sc.nextLine();

        String lines[] = new String[n];

        System.out.println(
            "Enter assembly program:");

        for(int i = 0; i < n; i++)
        {
            lines[i] = sc.nextLine();
        }

        ArrayList<String> extdef =
            new ArrayList<>();

        ArrayList<String> extref =
            new ArrayList<>();

        ArrayList<Symbol> symtab =
            new ArrayList<>();

        int locctr = 0;

        for(int i = 0; i < n; i++)
        {
            String line =
                lines[i].trim();

            String parts[] =
                line.split("\\s+");

            // START
            if(line.contains("START"))
            {
                locctr =
                    Integer.parseInt(
                        parts[2], 16);
            }

            // EXTDEF
            else if(line.contains("EXTDEF"))
            {
                String symbols[] =
                    parts[1].split(",");

                for(String s : symbols)
                {
                    extdef.add(s);
                }
            }

            // EXTREF
            else if(line.contains("EXTREF"))
            {
                String symbols[] =
                    parts[1].split(",");

                for(String s : symbols)
                {
                    extref.add(s);
                }
            }

            // END
            else if(line.contains("END"))
            {
                break;
            }

            else
            {
                // Label present
                if(parts.length == 3)
                {
                    symtab.add(
                        new Symbol(
                            parts[0],
                            locctr));
                }

                // All instructions = 3 bytes
                locctr += 3;
            }
        }

        // PRINT D RECORD
        System.out.print("\nD^");

        for(String s : extdef)
        {
            for(Symbol sym : symtab)
            {
                if(sym.name.equals(s))
                {
                    System.out.print(
                        s + "^" +
                        String.format(
                            "%06X",
                            sym.address)
                        + "^");
                }
            }
        }

        // PRINT R RECORD
        System.out.print("\nR^");

        for(String s : extref)
        {
            System.out.print(s + "^");
        }

        // PRINT SYMBOL TABLE
        System.out.println(
            "\n\nLOCAL SYMBOL TABLE");

        System.out.printf(
            "%-10s %-10s\n",
            "Symbol",
            "Value");

        for(Symbol s : symtab)
        {
            System.out.printf(
                "%-10s %-10s\n",
                s.name,
                String.format(
                    "%06X",
                    s.address));
        }
    }
}

