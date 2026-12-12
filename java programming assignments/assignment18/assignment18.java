import javax.swing.*;
class base {
    int num;
    base(){
        num = Integer.parseInt(JOptionPane.showInputDialog("Enter a 4 Digit Number -- "));
    }
}

class derived extends base{
    int count;
    derived(){
        count=0;
    }
    void checkAndPrint(){

        int mul = 1;
        if(num>= 1000 && num<= 9999){
            int n = num;
            for( ; n>0; n = n/10){
                int temp = n%10;
                count = 0;
                for(int i = 2; i<temp; i++){
                    if(temp%i == 0){count++;}
                }
            if(count == 0){
               mul = mul * temp;}
               else{mul=0;}
        }
            System.out.print("Multiplication of All Prime Digits Available in Number " + num + " are -- " + mul);
      }
        else{
            System.out.println("You entered wrong input. Please enter a 4 digit number...\n");
        }
    }
}

public class assignment18{
    public static void main(String args[]){
        derived d = new derived();
        d.checkAndPrint();
    }
}