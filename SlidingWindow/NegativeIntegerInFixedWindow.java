package SlidingWindow;
import java.util.*;

public class NegativeIntegerInFixedWindow {
    public static void main(String[] args) {
    int[] arr={12,-1,-7,8,-15,30,16,28};
    int k=3;
    int n=arr.length;
    Queue<Integer> queue=new LinkedList<>();
    int index=0;
    while(index<k){
        if(arr[index]<0){
            queue.offer(arr[index]);
        }
        index++;
    }
    int[] res=new int[n-k+1];
    res[0]=(queue.isEmpty())?0:queue.peek();
    for(int i=1;i<n-k+1;i++){
        if(arr[i-1]<0){
            queue.poll();
        }
        if(arr[i+k-1]<0){
            queue.offer(arr[i+k-1]);
        }
        res[i]=(queue.isEmpty())?0:queue.peek();
    }
    System.out.println(Arrays.toString(res));
  }


}
