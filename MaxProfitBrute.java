import java.util.Scanner;

public class MaxProfitBrute {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        
        System.out.println("Enter profits and losses:");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }
        int max=a[0];
        int start=0,end=0;

        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int sum=0;
                for(int k=i;k<=j;k++){          //TIME COMPLEXITY = O(n^3)
                    sum+=a[k];
                }
                if(sum>max){
                    max=sum;
                    start=i;
                    end=j;
                }
            }
        }

        System.out.println("Maximum Profit: "+max);
        System.out.print("Subarray: [");
        for(int i=start;i<=end;i++){
            System.out.print(a[i]);
            if(i<end){
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
