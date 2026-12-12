import java.util.Scanner;
class assignment21{
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number -- ");
        int n = sc.nextInt();
        System.out.println();

        char c[] = String.valueOf(n).toCharArray();
        for(int i =0; i<c.length; i++){
            if(i%2 == 1){
                char t = c[i];
                c[i] = c[i-1];
                c[i-1] = t;
            }
        }
        int out = Integer.valueOf(String.valueOf(c));
        System.out.println("After performing the swapping between even and odd position values of " + n + ", The output is " + out);
    }
}