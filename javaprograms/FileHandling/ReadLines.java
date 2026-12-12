package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadLines {
    public  static  void main(String[] args)throws IOException {
        int lines=0;
        int words=0;
        try{
            BufferedReader br=new BufferedReader(new FileReader("Sample.txt"));
            String s;

            while ((s=br.readLine())!=null){
                lines++;
                String arr[]=s.trim().split("\\s+");
                if(!s.trim().isEmpty()){
                    words=words+ arr.length;
                }
            }
            System.out.println("Number of Lines:"+lines);
            System.out.println("Number of words:"+words);
        } catch (IOException e) {
            System.out.println("Error while reading Lines");
        }
    }
}
