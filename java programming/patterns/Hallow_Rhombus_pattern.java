import java.util.*;
public class Hallow_Rhombus_pattern {
    public static void Hallow_Rhombus(int N){
        for(int i=N;i>0;i--){
            //spaces
            for(int j=1;j<i;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=N;j>0;j--){
                if(i==1||j==1||i==N||j==N){
                    System.out.print("*");
                }else System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Hallow_Rhombus(N);
    }
}
