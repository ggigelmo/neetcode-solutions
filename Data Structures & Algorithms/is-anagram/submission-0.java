class Solution {
    public boolean isAnagram(String s, String t) {
        //loop trhough every char, add it to a hash table
        //if for looping t all chars are there

        
        //running time is O(n + m), so you can do 
        //two separate loops 


        //could also sort the chars in an array, and check
        //they are equal with array deep equals, but sorting takes 
        //nlogn
        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();
        Arrays.sort(tArray);
        Arrays.sort(sArray);
        if (s.length() != t.length()){
            return false;
        }
        else{
            for (int i = 0; i < s.length(); i++){
                if (tArray[i] != sArray[i]){
                    return false;
                }
            }
        }
        return true;


    }
}
