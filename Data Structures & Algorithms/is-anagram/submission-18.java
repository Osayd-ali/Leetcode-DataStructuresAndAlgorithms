// Input: Given two strings s and t, return true if both strings are anagrams of each other
// anagram means both strings must have same characters occurring same number of times but can be in different order
// so, brute force way of approaching this would be, 
// sort the character array equivalents of both strings and check if the sorted arrays are equal
// if they are, then both strings are anagrams of each other
// time complexity: O(n logn) + O(n logn), since sorting step is involved twice
class Solution {
    public boolean isAnagram(String s, String t) {
        char[] schar = s.toCharArray();
        char[] tchar = t.toCharArray();
        Arrays.sort(schar);
        Arrays.sort(tchar);
        return Arrays.equals(schar, tchar);
    }
}
