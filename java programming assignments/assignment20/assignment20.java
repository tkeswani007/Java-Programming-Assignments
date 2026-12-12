class assignment20{
    public static void main(String args[]){
        
        String s = "There are 19 chairs, 55 desks, 12 pens, 1 blackboard, 11 cups and 2 fans.";
        System.out.println("Your string is " + s + "\n");
        int sum = 0;
        int td = 0;
        for(int i =0; i<s.length(); i++){
            if(s.charAt(i)>=48 && s.charAt(i)<=57){
                td = td *10 + (Integer.valueOf(s.charAt(i))-48);
            }
            else{
                sum = sum + td;
                td=0;
            }
        }
        System.out.println("Sum of all positive integers in a sentence is " + sum);
    }
}