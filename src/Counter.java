import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Counter {
    private int wordCount;
    private int charCount;
    private int lineCount;

    public Counter() {
        this.wordCount = 0;
        this.charCount = 0;
        this.lineCount = 0;
    }

    public void count(String pathFile) {
        try (BufferedReader file = new BufferedReader(new FileReader(pathFile))) {
            String line;
            while ((line = file.readLine()) != null) {
                lineCount++;
                String[] words = line.trim().split("\\s+");
                wordCount += words.length;
                charCount += line.length();
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + pathFile);
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
    }

    public void printCount() {
        System.out.println("File statistics:");
        System.out.println("Total lines: " + lineCount);
        System.out.println("Total words: " + wordCount);
        System.out.println("Total characters: " + charCount);
    }


}
