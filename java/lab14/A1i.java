import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class A1i{
    public static void main(String[] args) {
        FileInputStream fis = null;

        int characters = 0;
        int words = 0;
        int lines = 0;

        boolean inWord = false;

        try {
            fis = new FileInputStream("file1.txt"); 
            int ch;
            while ((ch = fis.read()) != -1) {
                characters++;
                if (ch == '\n') {
                    lines++;
                }
                if (ch == ' ' || ch == '\n' || ch == '\t') {
                    inWord = false;
                } else if (!inWord) {
                    inWord = true;
                    words++;
                }
            }

            if (characters > 0) {
                lines++;
            }

            System.out.println("Characters: " + characters);
            System.out.println("Words: " + words);
            System.out.println("Lines: " + lines);

        } 
        catch (FileNotFoundException e) {
            System.out.println("Error: File does not exist.");
        } 
        catch (IOException e) {
            System.out.println("Error reading the file.");
        } 
        finally {
            try {
                if (fis != null) {
                    fis.close();
                }
            } 
            catch (IOException e) {
                System.out.println("Error closing file.");
            }
        }
    }
}
