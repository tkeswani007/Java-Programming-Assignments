import javax.swing.*;
class BinaryToDecimal{
    BinaryToDecimal(){
        String s = JOptionPane.showInputDialog("Enter a Binary Number -- ");
        int out = 0, x = 0;
        for(int i =  s.length()-1; i>=0; i--, x++){
            out = out + ((Integer.valueOf(s.charAt(i))-48) * ((int)(Math.pow(2,x))));
        }
        System.out.println("Decimal of " + s + " is " + out);
    }
}
public class assignment17{
    public static void main(String args[]){
         BinaryToDecimal b = new BinaryToDecimal();
    }
}