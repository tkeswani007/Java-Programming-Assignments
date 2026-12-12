class Assignment10{
String s;
Assignment10(){ 
s = "hello world";
System.out.println("Original String --" + s + "\n\n");
}
void convertFisrtLetterUpper(){ 
char c[] = s.toCharArray(); for( int i = 
0; i < c.length; i++){ if( i == 0 || c[i -
1] == ' '){ c[i] = 
Character.toUpperCase(c[i]);
}
}
s = String.valueOf(c);
System.out.println("After Conversion String is --" + s + "\n");
}
public static void main(String args[])
{
Assignment10 a = new Assignment10();
a.convertFisrtLetterUpper();
}
}
