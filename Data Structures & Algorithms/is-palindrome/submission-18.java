//Input: Gven a string s
// Return true if the string is palindrome
// Palindrome means the string spells the same forwards and backwards, ignoring all non alphanumeric characters. It must also disregard white spaces. 
// Palindrome is also case insensitive
class Solution {
    public boolean isPalindrome(String s) {
        // Before we write the algorithm to check if the string is palindrome or not
        // We would first need to build a cleaned version of the string
        // Also convert it to common casing for characters, as palindrome is case insensitive, but the character comparison in programming is case sensitive. 
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                sb.append(Character.toLowerCase(s.charAt(i)));
            }
        }
        String cleanedStr = sb.toString();
        // Use a convergent two pointer approach
        // Compare the chars at left and right indices, as long as they are equal keep decrementing right index and keep incrementing left index. 
        // If at any point, chars are not equal return false
        int left = 0;
        int right = cleanedStr.length() - 1;
        while(left < right){
            if(cleanedStr.charAt(left) != cleanedStr.charAt(right)){
                return false;
            }
            left++;
            right--;
        }        
        return true;
    }
}
