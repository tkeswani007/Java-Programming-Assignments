class Assignment8{
    void series1(){
        System.out.println("\nSERIES..");
        System.out.println("\nSeries 1 is ---> \n");
        int i, N=5, sum = 0;
        for(i=1; i<=N; i++){
            System.out.println(i + " * " + i + " = " + (i*i));
            sum = sum + (i*i);
        }
         System.out.println("\nThe sum of above series is -- " + sum);
    }

    void series2(){
        System.out.println("\nSeries 2 ---> \n");
        int i, n=5, sum = 0, sum1 = 0;
        System.out.println("Input value of nth term -- " + n);
        for(i=1;  i<=n; i++){
            for(int j = 1; j<=i;  j++){
                System.out.print(j);
                System.out.print((j<i) ? " + ": " ");
            }
            sum = sum + i;
            sum1 = sum1 + sum;
            System.out.println("= " + sum);
        }
        System.out.println("The sum of above series is " + sum1);
    }

    public static void main(String[] args){
        Assignment8 x = new Assignment8();
        x.series1();
        x.series2();
    }
}