package FileHandling;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TryWithResources {
    public static  void main(String[] args) throws IOException {
        Scanner sc=new Scanner(System.in);
        String data=sc.nextLine();
        try(FileWriter fw=new FileWriter("Sample.txt")){
            fw.write(data);
        }catch (IOException e){
            System.out.println("Error while writing");
        }
        try(FileReader fr=new FileReader("Sample.txt")){
            int line;
            while((line=fr.read())!=-1){
                System.out.print((char)line);
            }
            System.out.println("\nFile Reading was done");
        }catch (IOException e){
            System.out.println("error while reading");
        }
        finally {
            System.out.println("Process done");
        }
    }
}
