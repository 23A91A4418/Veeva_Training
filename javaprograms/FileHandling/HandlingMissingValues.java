/*Objective: Read student records and identify:
- Missing student names.
- Missing ages.
- Invalid ages (letters instead of numbers).
- Missing departments.
- Incorrect number of columns.*/
package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class HandlingMissingValues {
    public static void main(String[] args)throws IOException {
        int valid=0;
        int invalid=0;
        try(BufferedReader br=new BufferedReader(new FileReader("Students.csv"))){
            String line;
            while((line=br.readLine())!=null){
                String arr[]=line.split(",",-1);
                if(arr.length!=3){
                    System.out.println("Invalid record"+line);
                    invalid++;
                    continue;
                }
                String name=arr[0].trim();
                String age=arr[1].trim();
                String dept=arr[2];
                if(name.isEmpty() || age.isEmpty() || dept.isEmpty()){
                    System.out.println("Missing value: "+line);
                    invalid++;
                    continue;
                }
                try {
                    int ageInt=Integer.parseInt(age);
                    if(ageInt<=0){
                        System.out.println("Invalid Age"+line);
                        invalid++;
                        continue;
                    }
                    System.out.println("Valid Record: "+name+","+age+","+dept+"\n");
                    valid++;
                }catch (NumberFormatException e){
                    System.out.println("Invalid Number Exception");
                }

            }
            System.out.println("Invalid Count: "+invalid);
            System.out.println("Valid Count: "+valid);
        }catch (IOException e){
            System.out.println("Error while Searching");
        }
    }
}
