package FileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class IOStreams {
    public static  void main(String[] args) throws IOException {
        try{
            FileInputStream fis=new FileInputStream("Sample.txt");
            FileOutputStream fos=new FileOutputStream("copy.txt");
            int data;
            while((data=fis.read())!=-1){
                fos.write(data);
                fos.close();
            }
            System.out.println("Copying using InputOutput Streams");
        }catch (IOException e){
            System.out.println("Error while copying");
        }
    }
}
