/*Read student records from a CSV file, extract their ages, calculate the total age and find the average.*/
package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileOps {
    public static void main(String[] args)throws IOException{
        int total_age=0;
        int count=0;
        try(BufferedReader br=new BufferedReader(new FileReader("Students.csv"))){
            String line;
            br.readLine();
            while((line=br.readLine())!=null){
                String arr[]=line.split(",");
                String name=arr[0];
                int age=Integer.parseInt(arr[1]);
                String dept=arr[2];
                total_age=total_age+age;
                count++;
                System.out.println(name+","+age+","+dept+"\n");
            }
            if(count>0){
                double avg=(double) total_age/count;
                System.out.println("Total Age: "+total_age);
                System.out.println("Average: "+avg);
                System.out.println("Total Students: "+count);
            }
        }catch (IOException e){
            System.out.println("Error while calculating");
        }
    }
}
