package FileHandling;
import java.io.*;
class Student implements Serializable{
    int id;
    String name;
    Student(int id,String name){
        this.id=id;
        this.name=name;
    }
}
public class Serialization {
    public static void main(String[] args) throws IOException{
        Student s=new Student(101,"Prasanna");
        FileOutputStream fout =
                new FileOutputStream("Sample.txt");

        ObjectOutputStream out =
                new ObjectOutputStream(fout);

        out.writeObject(s);

        out.close();

        System.out.println("Object saved successfully");
    }
}
