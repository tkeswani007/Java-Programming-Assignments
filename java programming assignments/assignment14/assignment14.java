import java.util.Scanner;
public class assignment14{
int A[][] = new int[5][5];
int B[][] = new int[5][5];
int C[][] = new int[5][5];
int r1 , r2 ,c1 ,c2 ;
Scanner x = new Scanner(System.in);
public static void main(String [] args){
assignment14 a14 = new assignment14();
a14.getSize();
}
void getSize(){
System.out.println("Enter Size of First Array:-");
System.out.print("Enter Row Size of First Array:-");
r1 = x.nextInt();
System.out.print("Enter Column of First Array:-");
c1 = x.nextInt();
System.out.println("Enter Size of Second Array:-");
System.out.print("Enter Row Size of Second Array:-");
r2 = x.nextInt();
System.out.print("Enter Column of Second Array:-");
c2 = x.nextInt();
if(check()==true){
getElement();
multiply();
}else{
System.out.println("Matrix Multiplication Not Possible.. Enter Valid Size");

}
}
boolean check(){
return (r1==c2 && r2==c1 && r1>0 && r2>0 && c1>0 && c2>0 && r1<=3 && r2<=3 && c1<=3 
&& c2<=3) ?true:false ;
}
void getElement(){
System.out.println("Enter First Array Elements:-");
for(int i = 0 ; i < r1 ; i++){
for(int j = 0 ; j < c1 ; j++){
A[i][j]=0;
System.out.print("Element A[" + i + "][" + j + "]:-");
A[i][j] = x.nextInt();
}
}
System.out.println("\n\nEnter Second Array Elements:-");
for(int i = 0 ; i < r2 ; i++){
for(int j = 0 ; j < c2 ; j++){
B[i][j]=0;
System.out.print("Element A[" + i + "][" + j + "]:-");
B[i][j] = x.nextInt();
}
}
}
void multiply(){
for(int i = 0 ; i < r1 ; i++){
for(int j = 0 ; j < c2 ; j++){
C[i][j]=0;
for(int k = 0 ; k < r2 ; k++){
C[i][j] += A[i][k]*B[k][j];
}
}
}
System.out.println("After Matrix Multiplication:-");
for(int i = 0 ; i < r2 ; i++){
for(int j = 0 ; j < c2 ; j++){
System.out.print(C[i][j] + " ");
}
System.out.println();
}
}
}
