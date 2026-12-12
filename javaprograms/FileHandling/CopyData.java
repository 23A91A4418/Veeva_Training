package FileHandling;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CopyData {
    public static void main(String[] args) throws IOException {
        try{
            FileReader fr=new FileReader("Sample.txt");
            FileWriter fw=new FileWriter("copy.txt");
            int ch;
            while ((ch=fr.read())!=-1){
                fw.write(ch);
            }
            System.out.println("Copied Sucessfully");
        } catch (IOException e) {
            System.out.println("Error while Copying file");
        }
    }
}
