package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferReader {
    public static  void main(String[] args)throws IOException {
        try{
            FileReader fr=new FileReader("Sample.txt");
            BufferedReader bf=new BufferedReader(fr);
            String line;
            while((line=bf.readLine())!=null){
                System.out.println(line);
            }
            System.out.println("File reading sucessfull");
        }catch (IOException e){
            System.out.println("Error while reading a file");
        }
    }
}
