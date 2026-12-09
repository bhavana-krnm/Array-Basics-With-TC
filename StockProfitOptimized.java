
import java.util.Scanner;

public class StockProfitOptimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];

        System.out.println("Enter stock prices:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }

        int min=a[0],max=0,buy=a[0],sell=a[0];

        for(int i=1;i<n;i++){
            int profit=a[i]-min;

            if(profit>max){
                max=profit;
                buy=min;
                sell=a[i];
            }

            if(a[i]<min){
                min=a[i];
            }
        }

        System.out.println("Maximum Profit: "+max);
        System.out.println("Buy Price: "+buy);
        System.out.println("Sell Price: "+sell);
    }
}
