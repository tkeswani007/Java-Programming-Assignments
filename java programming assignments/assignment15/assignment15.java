import java.util.Scanner;
class matrix {
    int arr[][] = new int[3][3];
    int r ,c , i , j;
    Scanner x = new Scanner(System.in);
    
    void getSize(){
        System.out.print("Enter Row Size of Array:-");
        r = x.nextInt();
        System.out.print("Enter Column of Array:-");
        c = x.nextInt();
    }
    void getElement(){
        System.out.print("Enter Array Elements:-");
        for(int i = 0 ; i < r ; i++){
           for(j = 0 ; j < c ; j++){
            arr[i][j] = x.nextInt();
        }
      }
    }
    void show(){
    System.out.println("Matrix is --");
    for(int i = 0 ; i < r ; i++){
    for(j = 0 ; j < c ; j++){
    System.out.print(arr[i][j] + " ");

    }
    System.out.println();
    }
    }
    void diagonalMatrix()
    {
        System.out.println("Diagonal Matrix -- \n");
        for(i = 0; i < arr.length ; i++){
          for(j = 0; j < arr[i].length ; j++){
             System.out.print((i==j)?(arr[i][j] + " "):"0 ");
            }
        System.out.println();
        }
    }
    void reversediagonalMatrix()
    {
        System.out.println("Reverse Diagonal Matrix -- \n");
        for(i = 0; i < arr.length ; i++){
           for(j = 0; j < arr[i].length ; j++){
            System.out.print((arr.length-i-1==j)?(arr[i][j] + " "):"0 ");
        }
        System.out.println();
    }
    }
    void transposeMatrix()
    {
        System.out.println("Transpose Matrix -- \n");
        for(i = 0; i < arr.length ; i++){
             for(j = 0; j < arr[i].length ; j++){
                  System.out.print(arr[j][i] + " ");
            }
        System.out.println();
        }
    }
    void sumEachRow()
    {
        System.out.println("Sum of each row in Matrix -- \n");
         for(i = 0; i < arr.length ; i++){
            int sum = 0;
                for(j = 0; j < arr[i].length ; j++){
                     System.out.print(arr[i][j] + " ");
                        sum += arr[i][j];
        }
        System.out.println(" = " + sum);
        }
    }
}
public class assignment15{
    public static void main(String args[]){
    matrix m = new matrix();
    m.getSize();
    m.getElement();
    m.show();
    m.diagonalMatrix();
    m.reversediagonalMatrix();
    m.transposeMatrix();
    m.sumEachRow();
  }
}