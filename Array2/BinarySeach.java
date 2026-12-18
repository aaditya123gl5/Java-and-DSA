package Array2;
import java.util.*;

public class BinarySeach {
    public static void main(String[] args) throws Exception {
    Scanner scn = new Scanner(System.in);
    int n = scn.nextInt();
    int[] arr = new int[n];
    for(int i = 0; i < arr.length; i++){
           arr[i] = scn.nextInt();
    }
    //int[] expected=heights.clone();
    // to create a clone array of array named heights
    int data=scn.nextInt();
    int l= 0;
    int h = arr.length - 1;
    while(l <= h){
        int m = l+ (h-l)/2;
        if(data > arr[m]){
           l= m + 1;
        } else if(data < arr[m]){
           h = m -1;
        } else {
            System.out.println(m);
            return;
        }
    }
     System.out.println(-1);
   }
} 
