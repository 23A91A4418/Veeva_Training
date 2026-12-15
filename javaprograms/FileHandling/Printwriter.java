package FileHandling;

import java.io.IOException;
import java.io.*;
public class Printwriter {
    public static void main(String[] args)throws IOException{
        PrintWriter pw=new PrintWriter("Sample.txt");
        pw.println("Java");
        pw.println("File Handling");
        String name = "Asha";
        int marks = 90;
        double percentage = 90.5;

        pw.printf("Name: %s%n", name);
        pw.printf("Marks: %d%n", marks);
        pw.printf("Percentage: %.2f", percentage);
        pw.close();
        System.out.println("Data Written");
    }
}
