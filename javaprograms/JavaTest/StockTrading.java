package JavaTest;

import java.util.Scanner;

public class StockTrading {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long[] price=new long[n];
        for(int i=0;i<n;i++){
            price[i]=sc.nextLong();
        }
        long min=price[0];
        int buyDay=-1; int sellDay=-1; int minDay=1;
        long maxProfit=0;
        for(int i=1;i<n;i++){
            long profit=price[i]-min;
            if(profit>maxProfit){
                maxProfit=profit;
                buyDay=minDay;
                sellDay=i+1;
            }
            if(price[i]<min) {
                min = price[i];
                minDay = i + 1;
            }
            }
        System.out.println(maxProfit+" "+buyDay+" "+sellDay);
        long totalProfit=0;
        for(int i=1;i<n;i++) {
            if (price[i] > price[i - 1]) {
                totalProfit += price[i] - price[i - 1];
            }
        }
        System.out.println(totalProfit);
    }
}
