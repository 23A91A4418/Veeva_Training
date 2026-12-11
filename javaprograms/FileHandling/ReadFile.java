package FileHandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {
    public static void main(String[] args) throws IOException {
        try {
            FileReader fr=new FileReader("Sample.txt");
            int ch;
            while ((ch=fr.read())!= -1){
                System.out.println((char)ch);
            }
        }catch (IOException e){
            System.out.println("Error While Reading");
        }
    }
}
