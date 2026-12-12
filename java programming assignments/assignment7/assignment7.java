import java.util.*;
class ass7{
    void findGCD(){
        System.out.println("gcd finder -- \n\n");
        Scanner x = new Scanner(System.in);
        System.out.println("enter number 1 --");
        int n1 = x.nextInt();
        System.out.println("enter number 2 --");
        int n2 = x.nextInt();
        int c=0, m = (n1< n2)?n1:n2;
        for(int i = 1; i<=m; i++){
            if(n1%i == 0 && n2%i == 0){
                c = i;
            }
        }
        System.out.println("GCD of " + n1 + " and " + n2 + " is " + c);

    }
     void CountEvenOdd(){
        System.out.println("\n\ncount even/odd numbers -- \n\n");
        Scanner x = new Scanner(System.in);
        System.out.println("enter number 1 --");
        int n3 = x.nextInt();
        int ec, oc, se, so, t = n3;
        ec = oc = se = so = 0;
        while(n3>0){
            if((n3%10)%2 == 0){
                ec++;
                se = se + (n3%10);

            }
            else{
                oc++;
                so = so + (n3 % 10);
            }
            n3 = n3/10;
        }
        System.out.println("sum and count of even and odd numbers of " + t );
        System.out.println("sum of even numbers - " + se + " and count of even numbers - " +  ec);
        System.out.println("sum of odd numbers - " + so + " and count of odd numbers - " +  oc);

    }
    public static void main(String[] args){
        ass7 x = new ass7();
        x.findGCD();
        x.CountEvenOdd();
    }
}