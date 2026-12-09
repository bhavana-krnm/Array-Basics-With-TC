
import java.util.Scanner;

public class StockProfitBrute {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];

        System.out.println("Enter stock prices:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }

        int max=0,buy=0,sell=0;

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){         //TIME COMPLEXITY = O(n^2)
                int profit=a[j]-a[i];

                if(profit>max){
                    max=profit;
                    buy=a[i];
                    sell=a[j];
                }
            }
        }

        System.out.println("Maximum Profit: "+max);
        System.out.println("Buy Price: "+buy);
        System.out.println("Sell Price: "+sell);
    }
}
