class Solution {
    public static boolean isAsciiAlphaNumeric(char ch) {
        //Have to ignore the spaces too
        return (ch >= 'a' && ch <= 'z') ||
           (ch >= 'A' && ch <= 'Z') ||
           (ch >= '0' && ch <= '9');
    }
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        s = s.replaceAll("[^a-zA-Z0-9]", "");
        char[] palindrome = new char[s.length()];
        int index = 0;
        char[] ch = s.toCharArray();
        for (int i = s.length() - 1; i >= 0; i--){
            
            palindrome[index] = ch[i]; 
            index++;
            
        }
        if(Arrays.equals(palindrome, ch)){
            return true;
            
        }
        else{
            return false;
        }
    }

}
