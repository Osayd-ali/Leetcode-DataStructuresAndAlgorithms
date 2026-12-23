// Input: Given two strings s and t
// return true if both strings are anagrams of each other
// anagram means both strings will have the same characters appearing same number of times but can be in different order
// both strings must be of same length for the algorithm to check if they are anagrams
// Brute force approach:
// sort the char array equivalents of both strings and check if the sorted char arrays are equal, if they are then return true
// however this takes in more memory 
// Since sorting step is also involved running time will be O(n log n)
class Solution {
    public boolean isAnagram(String s, String t) {
        char[] schar = s.toCharArray();
        char[] tchar = t.toCharArray();

        Arrays.sort(schar);
        Arrays.sort(tchar);

        return Arrays.equals(schar, tchar);
    }
}
