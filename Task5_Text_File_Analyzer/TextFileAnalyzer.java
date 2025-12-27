package Task5_Text_File_Analyzer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class TextFileAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file name (with path if needed): ");
        String fileName = sc.nextLine();

        int lines = 0;
        int words = 0;
        int characters = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;
            while ((line = br.readLine()) != null) {
                lines++;
                characters += line.length();

                String[] wordArray = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    words += wordArray.length;
                }
            }

            System.out.println("\n--- File Analysis ---");
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + characters);

        } catch (IOException e) {
            System.out.println("❌ Error reading file: " + e.getMessage());
        }

        // Word search
        System.out.print("\nEnter a word to search: ");
        String searchWord = sc.nextLine();
        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] wordArray = line.split("\\s+");
                for (String w : wordArray) {
                    if (w.equalsIgnoreCase(searchWord)) {
                        count++;
                    }
                }
            }

            System.out.println("The word '" + searchWord + "' appears " 
                + count + " times.");

        } catch (IOException e) {
            System.out.println("❌ Error searching word.");
        }

        sc.close();
    }
}
