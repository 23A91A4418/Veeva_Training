package ExceptionHandling;

import java.util.Scanner;

public class ArithmeticException {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        try{
            int result=a/b;
            System.out.println(result);
        } catch (java.lang.ArithmeticException e) {
            System.out.println("Cannot Divide a Number by Zero");
        }
    }
}
