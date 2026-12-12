class Assignment6{
    
    void pattern1(String s)
    {
        System.out.println("\nPattern 1 - \n");
        for(int i = 0; i<s.length();i++){
            System.out.println(s.substring(0,s.length()-i));
        } 
    }
    void pattern2(int n)
    {
        System.out.println("\nPattern 2 - \n");
        for(int i = 1;i<=n;i++){
            for(int j = 1; j<=n*n ; j++){
            System.out.print((j == i || j == (n+n-i) || j == (n+n+i-2) 
            || j == (n*4)-i-2 || j == (n*4)+i-4 || j == (n*6)-i-4)? "x ": "  " );
    }
     System.out.println();
        }
    }
    
    public static void main(String args[])
    {
        Assignment6 d = new Assignment6();
        d.pattern1("rahul");
        d.pattern2(5);

    }
}