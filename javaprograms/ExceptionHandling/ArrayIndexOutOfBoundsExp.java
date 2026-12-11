package ExceptionHandling;

import java.util.Scanner;

public class ArrayIndexOutOfBoundsExp {
    public static  void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for (int i = 0; i <n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Enter index to access");
        int index=sc.nextInt();
        try{
            System.out.println("Array Element at index:"+a[index]);
        } catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid Index");
        }
        finally {
            System.out.println("Completed");
        }
    }
}
