package FileHandling;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WriteData {
    public static  void main(String[] args) throws IOException {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        try{
            FileWriter f1=new FileWriter("Sample.txt",true);
            f1.write("\n"+s);
            f1.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
