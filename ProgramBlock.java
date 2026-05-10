
import java.util.*;

class Block
{
    int blockNo;
    String blockName;
    int length;

    Block(int blockNo, String blockName)
    {
        this.blockNo = blockNo;
        this.blockName = blockName;
        this.length = 0;
    }
}

public class ProgramBlock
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

        ArrayList<Block> blocks =
            new ArrayList<>();

        // Default block
        Block current =
            new Block(1, "DEFAULT");

        blocks.add(current);

        int nextBlockNo = 2;

        for(int i = 0; i < n; i++)
        {
            String line =
                lines[i].trim();

            if(line.isEmpty())
            {
                continue;
            }

            String parts[] =
                line.split("\\s+");

            // USE directive
            if(parts[0].equals("USE"))
            {
                String blockName =
                    parts[1];

                boolean found = false;

                // Check existing blocks
                for(Block b : blocks)
                {
                    if(b.blockName.equals(blockName))
                    {
                        current = b;
                        found = true;
                        break;
                    }
                }

                // New block
                if(!found)
                {
                    Block newBlock =
                        new Block(
                            nextBlockNo,
                            blockName);

                    blocks.add(newBlock);

                    current = newBlock;

                    nextBlockNo++;
                }
            }

            // Ignore START and END
            else if(line.contains("START")
                 || line.contains("END"))
            {
                continue;
            }

            else
            {
                // RESW
                if(line.contains("RESW"))
                {
                    int value =
                        Integer.parseInt(
                            parts[parts.length-1]);

                    current.length +=
                        3 * value;
                }

                // RESB
                else if(line.contains("RESB"))
                {
                    int value =
                        Integer.parseInt(
                            parts[parts.length-1]);

                    current.length += value;
                }

                // BYTE
                else if(line.contains("BYTE"))
                {
                    String value =
                        parts[parts.length-1];

                    // C='ABC'
                    if(value.startsWith("C"))
                    {
                        current.length +=
                            value.length() - 4;
                    }

                    // X='F1'
                    else if(value.startsWith("X"))
                    {
                        current.length +=
                            (value.length()-4)/2;
                    }
                }

                // Normal instruction
                else
                {
                    current.length += 3;
                }
            }
        }

        // PRINT BLOCK TABLE
        System.out.println(
            "\nBLOCK TABLE");

        System.out.printf(
            "%-10s %-15s %-10s\n",
            "BlockNo",
            "BlockName",
            "Length");

        for(Block b : blocks)
        {
            System.out.printf(
                "%-10d %-15s %-10X\n",
                b.blockNo,
                b.blockName,
                b.length);
        }
    }
}

