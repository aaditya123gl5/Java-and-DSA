package SlidingWindow;
import java.util.*;

public class MaximumSumSubarray {
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        System.out.println("Enter array size");
        int n=scn.nextInt();
        System.out.println("Enter window size");
        int k=scn.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=scn.nextInt();
        }
        int result=sumSubarray(arr,k);
        System.out.println("Maximum sum of subarray " + result);
    }
    public static int sumSubarray(int[] arr,int k){
        int globSum=0;
        int locSum=0;
        for(int i=0;i<k;i++){
            locSum+=arr[i];
        }
        globSum=locSum;
        for(int i=1;i<=arr.length-k;i++){
            int prev=arr[i-1];
            int next=arr[i+k-1];
            locSum=locSum+next-prev;
            globSum=Math.max(locSum,globSum);

        }
        return globSum;
    }
}
