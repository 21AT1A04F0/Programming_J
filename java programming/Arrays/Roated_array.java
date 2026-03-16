import java.util.*;
public class Roated_array {
    public static void RotatedArray(int[] arr){
        System.out.print("The Rotated Array is arr[N] = ");
        int start = 0;
        int end = arr.length-1;
        while(start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array(N): ");
        int N = sc.nextInt();
        int arr[] = new int[N];
        System.out.print("Enter the array Elements = ");
        for(int i=0;i<N;i++){
            arr[i] = sc.nextInt();
        }
        RotatedArray(arr);
        for(int i=0;i<N;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
