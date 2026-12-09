import java.util.Arrays;
import java.util.Scanner;

public class ZerosToEndBrute {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        
        System.out.println("Enter elements:");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }
        int[] b=new int[n];
        int k=0;
        for(int i=0;i<n;i++){
            if(a[i]!=0){
                b[k]=a[i];
                k++;
            }
        }
         System.out.println(Arrays.toString(b));
    }
}
