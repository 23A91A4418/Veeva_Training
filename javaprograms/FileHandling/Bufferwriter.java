package FileHandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Bufferwriter {
    public static  void main(String[] args)throws IOException {
        Scanner sc=new Scanner(System.in);
        String text=sc.nextLine();
        try{
            FileWriter fw=new FileWriter("Sample.txt");
            BufferedWriter bw=new BufferedWriter(fw);
            bw.write(text);
            bw.newLine();
            bw.close();
            System.out.println("Buffer writing completed");
        }catch (IOException e){
            System.out.println("Error while Reading a file");
        }
    }
}
