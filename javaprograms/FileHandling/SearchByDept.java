/*Take a department name from the user and display all students belonging to that department.*/
package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class SearchByDept {
    public static void main(String[] args) throws IOException {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Department to search");
        String dept= sc.nextLine();
        boolean found=false;
        try(BufferedReader br=new BufferedReader(new FileReader("Students.csv"))){
            String line;
            br.readLine();
            while((line=br.readLine())!=null){
                String arr[]=line.split(",");
                String d=arr[2];
                if(d.equalsIgnoreCase(dept)){
                    System.out.println("Students Belong to Department "+dept);
                    System.out.println("Student Name: "+arr[0]);
                    System.out.println("Student Age: "+Integer.parseInt(arr[1]));
                    found=true;
                }
            }if(!found){
                System.out.println("Department Not Found");
            }
        }catch (IOException e){
            System.out.println("Error while Searching");
        }
    }
}
