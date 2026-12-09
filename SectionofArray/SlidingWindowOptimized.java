import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;
public class SlidingWindowOptimized{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.println("Enter elements:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Enter K:");
        int k=sc.nextInt();
        Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!dq.isEmpty() && dq.peekFirst()<=i-k){            //TIME COMPLEXITY = O(n)
                dq.pollFirst();
            }
            while(!dq.isEmpty() && a[dq.peekLast()]<=a[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
            if(i>=k-1){
                System.out.print(a[dq.peekFirst()]+" ");
            }
        }
    }
}