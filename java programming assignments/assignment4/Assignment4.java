import java.util.Scanner;
public class Assignment4
{
    public static void main(String args[]){
        int limit , arm , i , t , p ;
        Scanner x = new Scanner(System.in);
        System.out.println("Enter the limit -- ");
        limit = x.nextInt();
        for( i = 1 ; i <= limit ; i++){
            t = i  ;
            p = String.valueOf(i).length();
            for(arm=0 ; t > 0 ; t = t / 10){
                arm = arm + (int)(Math.pow(t%10 ,p));
            System.out.print((arm == i)? i + "  " : "");
        }
    }
}
}