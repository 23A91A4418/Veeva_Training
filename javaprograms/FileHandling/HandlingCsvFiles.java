package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class HandlingCsvFiles {
    public static void main(String[] args) throws IOException {
        try(BufferedReader br=new BufferedReader(new FileReader("Students.csv"))){
            String line;
            String header=br.readLine();
            System.out.println(header);
            while((line=br.readLine())!=null){
                String arr[]=line.split(",");
                System.out.print("\nStudent Name: "+arr[0]);
                System.out.print("\nAge: "+Integer.parseInt(arr[1]));
                System.out.print("\nDepartment: "+arr[2]);
                System.out.print("\n--------------");
            }
        }catch (IOException e){
            System.out.println("Error while Reading File");
        }
    }
}
