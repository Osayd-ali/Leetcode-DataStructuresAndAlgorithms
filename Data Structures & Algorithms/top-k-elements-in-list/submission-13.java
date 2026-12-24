// Input: Given an array of integers nums and an integer k
// return the k most frequent elements in the array
// so we have to have a frequency map of each element and their number of occurrences to determine the k most frequent elements
// but since a hash map is an unordered collection, we cannot just sort it directly in  descending order
// we will need to create a list representation of map entries and then sort this list in descending order
// finally return the keys of k most frequent elements
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int num: nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Map.Entry<Integer, Integer>> lst = new ArrayList<>(map.entrySet());

        lst.sort((a,b) -> b.getValue() - a.getValue());

        // Create a result array of size k
        int[] result = new int[k];

        // fill in with the top k elements
        // access each map entry and get the key associated with the map entry
        for(int i=0; i<k; i++){
            result[i] = lst.get(i).getKey();
        }

        return result;
    }
}
