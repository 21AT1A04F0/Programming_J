import java.util.*;
public class Binary_Search {
    public static int Binarysearch(int arr[], int key){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = (start+end)/2;
            if(arr[mid]==key) return mid;
            else if(arr[mid]<key) start = mid+1;
            else end = mid-1;
        }
        return -1;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of arry: ");
        int N = sc.nextInt();
        System.out.println("Enter the arry elements: ");
        int arr[] = new int[N];
        for(int i=0;i<N;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the Key value");
        int key = sc.nextInt();
        int found = Binarysearch(arr,key);
        if(found!=-1) System.out.println("Key found in the index = "+found);
        else System.out.println("Key not Found");
    }
}
