import java.util.Scanner;
public class Assignment5{
    void pattern1(int n){
        System.out.println("\nPattern 1\n");
        int i , j ;
        for(i = 1 ; i <= n ; i++){
            System.out.print("  ".repeat(n-i));
            for(j = 1 ; j <= i+i-1 ; j++){
                System.out.print("X ");
            }
            System.out.print("\n");
        }
        System.out.print("\n");
    }
    void pattern2(int n){
        System.out.println("Pattern 2\n");
        int i;
        for(i = 1 ; i <= n ; i++){
            System.out.println((i%2==0)?"---*******---":"-----***-----");
        }
        System.out.print("\n");
    }
    void pattern3(int n){
        System.out.println("Pattern 3\n");
        int i , j , x;
        for(i = 1 ; i <= n ; i++){
            System.out.print("  ".repeat(n-i));
            for(j = 1 , x=1 ; j <= i+i-1 ; j++){
                System.out.print(x + " ");
                x = (j<i)?++x:--x;
            }
            System.out.print("\n");
        }
    }
    public static void main(String [] args){
        Assignment5 a5 = new Assignment5();
        Scanner x = new Scanner(System.in);
        System.out.print("\nEnter a Number -- ");
        int n = x.nextInt();
        a5.pattern1(n);
        a5.pattern2(n);
        a5.pattern3(n);
    }
}