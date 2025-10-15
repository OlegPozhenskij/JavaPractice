package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic2_Exceptions.task5_Finally;

import java.io.*;

public class FinallyDemo {
    public static void main(String[] args) {
        try (InputStreamReader isr = new InputStreamReader(System.in)) {
            int i = isr.read();
            System.out.println("Прочитан символ: " + (char) i + " (код: " + i + ")");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // либо

        InputStream stream = null;
        try {
            stream = new FileInputStream("file.txt");
            // используем...
        } catch (FileNotFoundException e) {
        } finally {
            if (stream != null) {
                try {
                    stream.close();
                } catch (IOException e) {

                }
            }
        }
    }
}
