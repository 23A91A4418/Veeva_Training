package FileHandling;

import java.io.File;
import java.io.IOException;

public class Create {
    public void main(String[] args) throws IOException {
        try {
            File f1=new File("Sample.txt");
            if(f1.createNewFile()){
                System.out.println("File Created Sucessfully");
            }else{
                System.out.println("File Already Exists");
            }
        }catch (IOException e){
            System.out.println("An error occured");
        }
    }
}
