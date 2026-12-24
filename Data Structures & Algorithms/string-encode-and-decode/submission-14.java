// Input: A List of strings
// design an algorithm to encode a list of strings into one string
// this encoded string is then sent over the network and is decoded back to the original list of strings

class Solution {
    // algorithm for encoding the strings into one string
    // we will have one concatenated string consisting of each string's length comma separated
    // followed by a delimiter
    // followed by concatenation of all strings. 
    public String encode(List<String> strs) {
        // we keep adding all the things into a string builder object, as strings are immutable
        StringBuilder sb = new StringBuilder();

        for(String str: strs){
            int length = str.length();
            sb.append(length).append(',');
        }
        sb.append('#');

        for(String str: strs){
            sb.append(str);
        }

        String encoded = sb.toString();

        return encoded;
    }

    // Once we've received the encoded string
    // how do we decode it?
    // one way of doing this would be
    // copy each specific length into an array list until we reach the delimiter
    // then we will initialise a result list consisting of each string
    // we then increment our pointer to jump to the starting character of our concat string
    // we access each length from our array list
    // then we extract the substring by providing i + length as end of substring
    // then we jump to the end of current substring, to then extract the next substring
    public List<String> decode(String str){

        List<Integer> lengths = new ArrayList<>();
        List<String> result = new ArrayList<>();

        int i = 0;

        while(str.charAt(i) != '#'){
            StringBuilder sb = new StringBuilder();
            // access each length until comma is encountered
            while(str.charAt(i) != ','){
                sb.append(str.charAt(i));
                i++;
            }
            lengths.add(Integer.parseInt(sb.toString()));
            i++;
        }
        i++;

        for(int sz: lengths){
            result.add(str.substring(i, i+sz));
            i = i+sz;
        }

        return result;
        
    }
}
