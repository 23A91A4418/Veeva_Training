package FileHandling;

import java.io.File;
import java.io.IOException;

public class FileExists {
    public static void main(String[] args) throws IOException {
        try{
            File f1=new File("Sample.txt");
            if(f1.exists()){
                System.out.println("File exists");
                System.out.println(f1.getAbsolutePath());
                System.out.println(f1.canRead());
                System.out.println(f1.canWrite());
                System.out.println(f1.isFile());
            }else{
                System.out.println("File doesn't exist");
            }
        }catch(Exception e){
            throw new IOException(e);
        }
    }
}
