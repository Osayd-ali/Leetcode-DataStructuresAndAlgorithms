//Input: given an integer array nums and an integer k
// Return the top k most frequent elements from the array 
// Algorithm
// build a frequency map of each element and their count
// as hashmap cannot be sorted, convert it into a list 
// sort the array list in decreasing order
// initialise a result array of size k
// fill in the result array with top k frequent elements from our sorted list
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num: nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        List<Map.Entry<Integer, Integer>> lst = new ArrayList<>(map.entrySet());
        lst.sort((a,b) -> b.getValue() - a.getValue());

        int[] result = new int[k];

        for(int i=0; i<k; i++){
            result[i] = lst.get(i).getKey();
        }

        return result;
    }
}
