import java.util.Scanner;
public class assignment11
{
    public static void main(String args[]){
    assignment11 a11 = new assignment11();
    Scanner x = new Scanner(System.in);
    System.out.print("Enter the size of array -- ");
    int size = x.nextInt();
    int arr[] = new int [size];
    System.out.println("Enter array element -- "); 
    for(int i = 0 ; i < arr.length ; i++){
        System.out.print("[ " + (i+1) + " ] -- ");
        arr[i] = x.nextInt();
    }
    int max1 , max2 , max3;
    max1 = max2 = max3 = arr[0];
    for(int i = 0 ; i < arr.length ; i++){
        if(arr[i] > max1){
        max3 = max2;
        max2 = max1;
        max1 = arr[i];
        }
        else if (arr[i] > max2 && arr[i] < max1 ){
        max3 = max2;
        max2 = arr[i];
        }
        else if (arr[i] > max3 && arr[i] < max2) {
        max3 = arr[i];
}
}


System.out.println("First Maximum -- " + max1);
System.out.println("Second Maximum -- " + max2);
System.out.println("Third Maximum -- " + max3);
}
}
