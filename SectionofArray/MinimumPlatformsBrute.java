import java.util.Scanner;
public class MinimumPlatformsBrute{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        int[] d=new int[n];
        for(int i=0;i<n;i++){
             a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
             d[i]=sc.nextInt();
        }
        int max=0;
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){           //TIME COMPLEXITY = O(n^2)
                if(a[j]<=a[i] && d[j]>=a[i]){
                    count++;
                }
            }
            if(count>max) max=count;
        }
        System.out.println("Minimum Platforms Required: "+max);
    }
}