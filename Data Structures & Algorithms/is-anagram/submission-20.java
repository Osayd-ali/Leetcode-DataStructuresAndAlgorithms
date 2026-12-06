// Input: Given two strings s and t, return true if both strings are anagrams of each other
// anagram means both strings must have same characters occurring same number of times but can be in different order
// so, brute force way of approaching this would be, 
// sort the character array equivalents of both strings and check if the sorted arrays are equal
// if they are, then both strings are anagrams of each other
// time complexity: O(n logn) + O(n logn), since sorting step is involved twice
class Solution {
    public boolean isAnagram(String s, String t) {
        // char[] schar = s.toCharArray();
        // char[] tchar = t.toCharArray();
        // Arrays.sort(schar);
        // Arrays.sort(tchar);
        // return Arrays.equals(schar, tchar);
        // While the brute force approach will take O(n log n) running time complexity, it is perhaps slow
        // Optimized approach: 
        // As the question mentions characters occurring same number of times
        // we have an opportunity to create a frequency map of each string's character and their count
        // if the map equivalents of both strings are equal, then return true
        Map<Character, Integer> map1 = new HashMap<>();
        for(char c: s.toCharArray()){
            map1.put(c, map1.getOrDefault(c, 0) + 1);
        }
        Map<Character, Integer> map2 = new HashMap<>();
        for(char c: t.toCharArray()){
            map2.put(c, map2.getOrDefault(c, 0) + 1);
        }

        return map1.equals(map2);
        // running time complexity for the above approach will be O(n) + O(n) = O(n)
    }
}
