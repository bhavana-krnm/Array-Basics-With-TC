import java.util.Scanner;
public class TrappingRainwaterOptimized{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.println("Enter building heights:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int left=0,right=n-1;
        int leftMax=0,rightMax=0,water=0;
        while(left<right){
            if(a[left]<a[right]){           //TIME COMPLEXITY = O(n)
                if(a[left]>=leftMax){
                    leftMax=a[left];
                }
                else{
                    water+=leftMax-a[left];
                }
                left++;
            }
            else{
                if(a[right]>=rightMax){
                    rightMax=a[right];
                }
                else{
                    water+=rightMax-a[right];
                }
                right--;
            }
        }
        System.out.println("Trapped Water: "+water+" Units");
    }
}