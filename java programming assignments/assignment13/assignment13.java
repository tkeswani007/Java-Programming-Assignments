import java.util.Scanner;
class ass13
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        int i, j;
        System.out.println("Enter position you want to shift --");
        int k = sc.nextInt();
        System.out.println();
        System.out.println("Array Elements are -- \n");
        for(i=0; i<arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println("\nShifting position is -- " + k + "\n");
        System.out.println("\nAfter shifting, Array Elements are\n");
        for(i=1; i<=k; i++){
            int t = arr[0];
            for(j=0; j<arr.length - 1; j++)
            {
                arr[j] = arr[j+1];
            }
            arr[arr.length-1] = t;
        }
        for(i = 0; i<arr.length; i++)
        {
             System.out.print(arr[i] + " ");
        }

    }
}