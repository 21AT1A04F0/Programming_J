import java.util.*;
public class Solid_Rhombus {
    public static void SRhombus(int N){
        for(int i=N;i>0;i--){
            //spaces
            for(int j=1;j<i;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1;j<=N;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        SRhombus(N);
    }
}
