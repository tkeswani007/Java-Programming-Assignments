class assignment19{
    public static void main(String[] args){

        boolean uc, lc, ss, nu, space, len;
        uc=lc=ss=nu=space=len=false;
        String pwd = "tarun23" , p = "";
        for(int i = 0; i<pwd.length(); i++){
            p = String.valueOf(pwd.charAt(i));
            if("ABCDEFGHIJKLMNOPQRSTUVWXYZ".contains(p)){uc=true;}
            if("abcdefghijklmnopqrstuvwxyz".contains(p)){lc=true;}
            if("0123456789".contains(p)){nu=true;}
            if("!@#$&_".contains(p)){ss=true;}
            if(" ".contains(p)){space=true;}
        }
        if(uc== true && lc == true && nu == true && ss == true && space == false && pwd.length()>=8){
            System.out.println("Password is perfect.. ");
        }
        else{
            System.out.println("Password is not perfect.. ");
            System.out.println("\nMismatch Criteria in Password is.. \n ");
            if(uc == false){
            System.out.println("Must include one upper case letter");
            }
             if(lc == false){
            System.out.println("Must include one lower case letter");
            }
             if(ss == false){
            System.out.println("Must include one special symbol letter");
            }
             if(nu == false){
            System.out.println("Must include one number value");
            }
             if(space == true){
            System.out.println("Must not include space");
            }
             if(pwd.length()<8){
            System.out.println("Password must be 8 characters or above");
            }
        }
    }
}

