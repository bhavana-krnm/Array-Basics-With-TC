import java.util.Scanner;
public class TrappingRainwaterBrute{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.println("Enter building heights:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int water=0;
        for(int i=0;i<n;i++){           //Time Complexity = O(N^2)
            int left=0,right=0;
            for(int j=0;j<=i;j++){
                if(a[j]>left) left=a[j];
            }
            for(int j=i;j<n;j++){
                if(a[j]>right) right=a[j];
            }
            water+=Math.min(left,right)-a[i];
        }
        System.out.println("Trapped Water: "+water+" Units");
    }
}