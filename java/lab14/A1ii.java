import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class A1ii{
    public static void main(String[] args) throws IOException {

        FileInputStream fis = new FileInputStream("bhumika1.txt");
        FileOutputStream fos = new FileOutputStream("bhumika2.txt");

        String content = "";
        int ch;

       
        while ((ch = fis.read()) != -1) {
            content = content + (char) ch;
        }

        String word1 = "word1";
        String word2 = "word2";

        int count = 0;
        int index = 0;

        
        while ((index = content.indexOf(word1, index)) != -1) {
            count++;
            index = index + word1.length();
        }

        
        content = content.replace(word1, word2);

        
        for (int i = 0; i < content.length(); i++) {
            fos.write(content.charAt(i));
        }

       
        fis.close();
        fos.close();

        
        System.out.println("Number of replacements: " + count);
    }
}