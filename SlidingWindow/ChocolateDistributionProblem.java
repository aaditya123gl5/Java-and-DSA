package SlidingWindow;
import java.util.*;
/* Each Array value represent number of chocolates in a packet.
Task is to distribute chocolate packtes among m student such that 
1.Get exactly one packet
2. Difference btw maximum no.of chocolates and minimum no.chocolate is minimum */

public class ChocolateDistributionProblem {
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        System.out.println("Enter number of packets");
        int n=scn.nextInt();
        ArrayList<Integer> arr=new ArrayList<>(n);
        for (int i=0;i<n;i++) {
              arr.add(scn.nextInt());
        }
        System.out.println("Number of students");
        int m=scn.nextInt();
        int result=findMinDiff(arr,n,m);
        System.out.println("Number of packets to be distributed " + result);
    }
    public static int findMinDiff(ArrayList<Integer> list,int n,int m){
         int res=Integer.MAX_VALUE;
         Collections.sort(list);
         for(int i=0;i<n-m+1;i++){
            int minElement=list.get(i);
            int maxElement=list.get(i+m-1);
            res=Math.min(res,maxElement-minElement);
         }
        return res;
    }
}
