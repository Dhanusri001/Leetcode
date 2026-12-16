class Solution {
    public boolean strongPasswordCheckerII(String password) {
        if(password.length()<8){
            return false;
        }
        boolean upper = false;
        boolean lower = false;
        boolean digit = false;
        boolean spl = false;

        String splchar = "!@#$%^&*()-+";

        for(int i=0;i<password.length();i++){
            int ch = password.charAt(i);

            if(Character.isLowerCase(ch)){
                lower = true;
            }
            else if(Character.isUpperCase(ch)){
                upper = true;
            }
            else if(Character.isDigit(ch)){
                digit = true;
            }
            else if(splchar.indexOf(ch)!=-1){
                spl = true;
            }

            if(i>0 && password.charAt(i)==password.charAt(i-1)){
                return false;
            }
        }

        return lower && upper && digit && spl;
    }
}