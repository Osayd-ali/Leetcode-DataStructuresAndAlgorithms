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
        // char[] schar = s.toCharArray();
        // char[] tchar = t.toCharArray();

        // Arrays.sort(schar);
        // Arrays.sort(tchar);

        // return Arrays.equals(schar, tchar);
        // Optimized approach
        // Create a frequency map for each character and their frequency for both strings
        // Check for the equality of both maps
        // Edge case: If two strings are of different lengths then return false
        if(s.length() != t.length()){
            return false;
        }

        Map<Character, Integer> map1 = new HashMap<>();

        for(char c: s.toCharArray()){
            map1.put(c, map1.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> map2 = new HashMap<>();

        for(char c: t.toCharArray()){
            map2.put(c, map2.getOrDefault(c, 0) + 1);
        }

        return map1.equals(map2);
    }
}
