import java.util.Scanner;
import java.util.Arrays;
public class MergeArraysBrute{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of 1st array:");
        int n=sc.nextInt();
        System.out.println("Enter size of 2nd array:");
        int m=sc.nextInt();
        int[] a=new int[n];
        int[] b=new int[m];
        int[] c=new int[n+m];
        System.out.println("Enter elements 1st array:");
        for(int i=0;i<n;i++) {
            a[i]=sc.nextInt();
        }
        System.out.println("Enter elements of 2nd array:");
        for(int i=0;i<m;i++) {
            b[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++) {          
            c[i]=a[i];
        }
        for(int i=0;i<m;i++) {
            c[n+i]=b[i];
        }
        Arrays.sort(c);
        System.out.println(Arrays.toString(c));
    }
}