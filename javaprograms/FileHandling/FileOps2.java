/*Take a student's name from the user, search for that student in a CSV file, and display their details if found.*/
package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class FileOps2 {
    public static  void main(String[] args) throws IOException {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name to Search: ");
        String s=sc.nextLine();
        boolean found=false;
        try(BufferedReader br=new BufferedReader(new FileReader("Students.csv"))){
            String line;
            br.readLine();
            while((line=br.readLine())!=null){
                String arr[]=line.split(",");
                String name=arr[0];
                if(name.equalsIgnoreCase(s)){
                    System.out.print("\nStudent Found!");
                    System.out.print("\nStudent Name: "+name);
                    System.out.print("\nStudent Age: "+Integer.parseInt(arr[1]));
                    System.out.println("\nDepartment: "+arr[2]);
                    found=true;
                    break;
                }
            }
            if(!found){
                System.out.println("Student Not found");
            }
        }catch (IOException e){
            System.out.println("Error while Searching");
        }
    }
}
