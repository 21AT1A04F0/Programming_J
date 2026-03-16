import java.util.*;
public class Inverted_star_pattern {
    public static void invertedpattern(int N){
        for(int i=N-1;i>=0;i--){
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        invertedpattern(N);
    }
}
