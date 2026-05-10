
import java.util.*;
import java.io.*;

class Deftab
{
    int index;
    String label;
    String mnemonic;
    String operand;

    Deftab(
        int index,
        String label,
        String mnemonic,
        String operand)
    {
        this.index = index;
        this.label = label;
        this.mnemonic = mnemonic;
        this.operand = operand;
    }
}

public class MacroProcessor
{
    public static void main(String[] args)
        throws Exception
    {
        File file =
            new File("sample.asm");

        Scanner sc =
            new Scanner(file);

        ArrayList<Deftab> deftab =
            new ArrayList<>();

        ArrayList<String> macroNames =
            new ArrayList<>();

        ArrayList<Integer> startPtr =
            new ArrayList<>();

        ArrayList<Integer> endPtr =
            new ArrayList<>();

        boolean insideMacro = false;

        int idx = 1;

        while(sc.hasNextLine())
        {
            String line =
                sc.nextLine();

            if(line.trim().isEmpty())
            {
                continue;
            }

            String parts[] =
                line.split("\\s+");

            // Detect MACRO
            if(parts.length >= 2 &&
               parts[1].equals("MACRO"))
            {
                insideMacro = true;

                macroNames.add(parts[0]);

                startPtr.add(idx);
            }

            // Store in DEFTAB
            if(insideMacro)
            {
                String label = "";
                String mnemonic = "";
                String operand = "";

                if(parts.length == 3)
                {
                    label = parts[0];
                    mnemonic = parts[1];
                    operand = parts[2];
                }
                else if(parts.length == 2)
                {
                    mnemonic = parts[0];
                    operand = parts[1];
                }
                else if(parts.length == 1)
                {
                    mnemonic = parts[0];
                }

                deftab.add(
                    new Deftab(
                        idx,
                        label,
                        mnemonic,
                        operand));

                idx++;

                // Detect MEND
                if(line.contains("MEND"))
                {
                    insideMacro = false;

                    endPtr.add(idx - 1);
                }
            }
        }

        // Print DEFTAB
        System.out.println(
            "\nDEFTAB / MDT");

        System.out.printf(
            "%-5s %-10s %-12s %-15s\n",
            "Idx",
            "Label",
            "Mnemonic",
            "Operand");

        for(Deftab d : deftab)
        {
            System.out.printf(
                "%-5d %-10s %-12s %-15s\n",
                d.index,
                d.label,
                d.mnemonic,
                d.operand);
        }

        // Print NAMTAB
        System.out.println(
            "\nNAMTAB / MNT");

        System.out.printf(
            "%-15s %-10s %-10s\n",
            "MacroName",
            "Start",
            "End");

        for(int i = 0;
            i < macroNames.size();
            i++)
        {
            System.out.printf(
                "%-15s %-10d %-10d\n",
                macroNames.get(i),
                startPtr.get(i),
                endPtr.get(i));
        }

        sc.close();
    }
}

