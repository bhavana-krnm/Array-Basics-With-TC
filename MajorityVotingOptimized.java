import java.util.Scanner;

public class MajorityVotingOptimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];

        System.out.println("Enter candidate IDs:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }

        int candidate=0,count=0;

        for(int i=0;i<n;i++){                  //Time Complexity = O(N)
            if(count==0){
                candidate=a[i];
            }
            if(a[i]==candidate){
                count++;
            }
            else{
                count--;
            }
        }

        count=0;
        for(int i=0;i<n;i++){
            if(a[i]==candidate){
                count++;
            }
        }

        if(count>n/2){
            System.out.println("Majority Candidate: "+candidate);
        }
        else{
            System.out.println("No majority candidate");
        }
    }
}