import java.sql.Time;
import java.util.Scanner;

public class MajorityVotingBrute {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];

        System.out.println("Enter candidate IDs:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }

        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){           //Time Complexity = O(N^2)
                if(a[i]==a[j]){
                    count++;
                }
            }
            if(count>n/2){
                System.out.println("Majority Candidate: "+a[i]);
                break;
            }
        }
    }
}