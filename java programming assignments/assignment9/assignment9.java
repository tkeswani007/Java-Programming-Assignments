public class assignment9{

    String s;
    assignment9()
    {
        s = "Hello World";
        System.out.println("String is:");
        System.out.println(s);
        System.out.println();
    }
    void withFunction(assignment9 x)
    {
        String s1 = x.s;
        String s2[] = s1.split(" "), s3 = "";
        for(int i =0; i<s2.length; i++){
            s3 = s2[i] + " " + s3;
        }
        
        System.out.println("Using with function, After reversing:");
        System.out.println(s3 + " ");
        System.out.println();
    }
    void withoutFunction(assignment9 x)
    {
        String s1 = x.s, s2="", s3="";
        for(int i =0; i<s1.length(); i++){
            if(s1.charAt(i) != ' '){
                s2 = s2 + s1.charAt(i);
                if(i == s1.length()-1){
                    s3 = s2 + " " + s3;
                }
            }
            else{
                s3 = s2 + " " + s3;
                s2 = "";
            }
        }
        System.out.println("Using without function, After reversing:");
        System.out.println(s3);
    }

    public static void main(String[] args)
    {
        assignment9 x = new assignment9();
        x.withFunction(x);
        x.withoutFunction(x);
    }
}