package ExceptionHandling;

import java.util.Scanner;

class InvalidAgeException extends Exception{
    InvalidAgeException(String message){
        super(message);
    }
}
public class Custom {
    static void checkAge(int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Age must be greater than 18");
        }
        System.out.println("Eligible");
    }
    public static void main(String[] args) throws InvalidAgeException {
        Scanner sc=new Scanner(System.in);
        int age= sc.nextInt();
        try {
            checkAge(age);
        }catch (InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}
