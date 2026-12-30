class Solution {
    public boolean isPalindrome(String s) {
        String c="";
        for(int i=0 ; i<s.length(); i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                c=c+(s.charAt(i));
            }
        }
        c=c.toLowerCase();
        s=c;
        for(int i=0 ; i<s.length()/2 ; i++){
            if(s.charAt(i)!=s.charAt(s.length()-1-i))return false;
        }

        return true;
    }
}