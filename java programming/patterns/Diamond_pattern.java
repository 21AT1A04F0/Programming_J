import java.util.*;
public class Diamond_pattern {
    public static void diamond(int N){
        //1st half
        for(int i=0;i<N;i++){
            //spaces
            for(int j=1;j<N-i;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=0;j<(2*i)+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //2nd half
        for(int i=N-2;i>=0;i--){
            //spaces
            for(int j=1;j<N-i;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=0;j<(2*i)+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        diamond(N);
    }
}
