import java.util.Scanner;

class assignment16 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println();
        int temp = n;
        int digits = 0;

        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }

        int[] a = new int[digits];
        temp = n;

        System.out.println("Output Format is: ");

        for (int i = digits - 1; i >= 0; i--) {
            a[i] = temp % 10;
            temp /= 10;
        }

        for (int i = 0; i < digits; i++) {
            int num = 0;

            for (int j = i; j < digits; j++) {
                num = num * 10 + a[j];
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
}