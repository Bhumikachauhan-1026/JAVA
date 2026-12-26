import java.io.FileInputStream;
import java.io.IOException;

public class B3{
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.out.println("Usage: java DigitFiveCount <filename>");
            return;
        }
        FileInputStream fis = new FileInputStream(args[0]);
        int ch;
        int count = 0;
        while ((ch = fis.read()) != -1) {
            if (ch == '5') {
                count++;
            }
        }
        fis.close();
        System.out.println("Occurrences of digit 5: " + count);
    }
}