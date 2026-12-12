package FileHandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLOutput;
import java.util.Scanner;

public class WritingCSV {
    public static void main(String[] args) throws IOException {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of Students: ");
        int n=sc.nextInt();
        sc.nextLine();
        try{
            BufferedWriter br=new BufferedWriter(new FileWriter("Students.csv"));
            br.write("Name,Age,Department\n");
            for(int i=1;i<=n;i++) {
                System.out.println("Enter Students details"+i);
                System.out.println("Name: ");
                String name=sc.nextLine();
                System.out.println("Age: ");
                int age=sc.nextInt();
                sc.nextLine();
                System.out.println("Department: ");
                String dept=sc.nextLine();
                br.write(name+","+age+","+dept+"\n");

            }
            br.close();
        }catch (IOException e){
            System.out.println("Error while writing");
        }
    }
}
