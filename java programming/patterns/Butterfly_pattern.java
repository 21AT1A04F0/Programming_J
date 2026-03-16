import java.util.*;
public class Butterfly_pattern {
    public static void Butterfly(int N){
        //1st half
        for(int i=1;i<=N;i++){
            //first star
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //spaces
            for(int j=1;j<=(N*2)-i*2;j++){
                System.out.print(" ");
            }
            //last stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //2nd half
        for(int i=N;i>0;i--){
            //1st star
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //spaces
            for(int j=1;j<=(N*2)-(i*2);j++){
                System.out.print(" ");
            }
            //last star
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Butterfly(N);
    }
}
