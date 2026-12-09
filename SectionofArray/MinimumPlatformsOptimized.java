import java.util.Scanner;
import java.util.Arrays;
public class MinimumPlatformsOptimized{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int[] a=new int[n];
        int[] d=new int[n];
        System.out.println("Enter first array ele:");
        for(int i=0;i<n;i++) {
            a[i]=sc.nextInt();
        }
        System.out.println("Enter second array ele:");
        for(int i=0;i<n;i++) {
            d[i]=sc.nextInt();
        } 
        Arrays.sort(a);
        Arrays.sort(d);
        int i=0,j=0,count=0,max=0;
        while(i<n){
            if(a[i]<=d[j]){
                count++;
                i++;
            }
            else{
                count--;
                j++;
            }
            if(count>max) max=count;
        }
        System.out.println("Minimum Platforms Required: "+max);
    }
}