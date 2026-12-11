//Input: given an array of strings
// Group all anagram strings together into sublists and return the global list 
// Anagrams can be identified if the sorted equivalent of multiple strings are equal
// Approach: We will build a map of sorted version of each string as key and a list containing anagrams of that sorted string as its associated value, this way we are mapping anagram strings to their sorted equivalent
// We will access each string from the input array \
// Convert it into a sorted version
// if the map does not contain the sorted version of current string, then we add the sorted version of current string as key and an empty list associated with it.
// Then we add the current original string into the list associated with its sorted version, to start grouping together this sorted string's anagrams. 
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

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
