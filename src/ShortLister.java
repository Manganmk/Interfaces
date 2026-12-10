import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ShortLister
{

    public static void main(String[] args)
    {

        JFileChooser chooser = new JFileChooser(".");
        chooser.setDialogTitle("Pick a text file");

        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION)
        {

            System.out.println("No file selected. Exiting.");
            return;

        }
        Path file = chooser.getSelectedFile().toPath();

        Filter filter = new ShortWordFilter();
        int totalWords = 0;
        int shortWords = 0;

        System.out.println("Short words (fewer than 5 letters) in " + file.getFileName() + ":");
        System.out.println("=".repeat(45));

        try (BufferedReader reader = Files.newBufferedReader(file))
        {

            String line;
            while ((line = reader.readLine()) != null)
            {

                String[] words = line.split("\\s+");
                for (String word : words)
                {

                    word = word.replaceAll("^[^A-Za-z0-9]+|[^A-Za-z0-9]+$", "");
                    if (word.isEmpty())
                    {

                        continue;

                    }
                    totalWords++;

                    if (filter.accept(word))
                    {

                        shortWords++;
                        System.out.println(word);

                    }
                }
            }
        }
        catch (IOException e)
        {

            System.out.println("Error reading the file: " + e.getMessage());
            return;

        }

        System.out.println("=".repeat(45));
        System.out.println("Found " + shortWords + " short words out of " + totalWords + " total words.");

    }
}