//Input: Given an array of strings strs
// group all anagrams together into sublists. 
// Return the list of common anagram sublists
// so basically make sublists of strings which are anagrams of each other
// an anagram means multiple strings will have the same characters appearing same number of times but can be in different order
// to group similar anagrams together we will build a map of sorted string and a sublist associated with it which takes in similar anagrams
// two strings are anagrams if their sorted versions are equal
// first we traverse the array of strings and visit each string
// we then make the sorted version of each string visited
// and then check if the sorted version of current string exists in the map or not
// if it does not exist, then we add the sorted version of current string as key and add an empty list as value associated with it
// and then add the original current string into the list associated with the sorted version in the map. 
// this way we are building the sublists of similar anagrams
// finally we return a list of all our map values 
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String str: strs){
            char[] chstr = str.toCharArray();

            Arrays.sort(chstr);

            String sortedstr = new String(chstr);

            if(!map.containsKey(sortedstr)){
                map.put(sortedstr, new ArrayList<>());
            }
            map.get(sortedstr).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
