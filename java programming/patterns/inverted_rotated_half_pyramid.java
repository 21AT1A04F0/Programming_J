import java.util.*;
public class inverted_rotated_half_pyramid {
    public static void IRHP(int num){
        for(int i=num;i>0;i--){
            for(int j=1;j<=num;j++){
                if(i<=j){
                    System.out.print('*');
                }else{
                    System.out.print(' ');
                }
            }
            System.out.println();
        }
    }
    public static void IRHP2(int num){
        for(int i=num;i>0;i--){
            //spaces
            for(int j=1;j<i;j++){
                System.out.print(' ');
            }
            //stars
            for(int j=i;j<=num;j++){
                System.out.print("*");
            }
            //line space
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        IRHP(N);
        IRHP2(N);
    }
}
