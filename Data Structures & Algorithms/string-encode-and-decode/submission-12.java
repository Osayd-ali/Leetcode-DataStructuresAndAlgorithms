//Design an algorithm to encode an input list of strings, into one global string
// The encoded string is then sent over the network, and should be decoded back to the original list of strings
// Algorithm to encode the given list of strings into one string
// The encoded string will be the concatenated version of all strings from the original list, followed by a delimeter, followed by the lengths of each string from the list
// For this, we first need to calculate the lengths of each string from the input list
// TO build our encoded string, we will be appending everything into a string builder object, as strings are immutable and are overrided for every modification we do. 
class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        // Access each string from the input list
        for(String str: strs){
            // calculate the length of each string, then append it into our string builder object followed by ,
            int length = str.length();

            sb.append(length).append(",");
        }
        sb.append("#");
        // Now append the concatenated version of all strings from the list
        for(String str: strs){
            sb.append(str);
        }

        String encodedStr = sb.toString();

        return encodedStr;        
    }
    public List<String> decode(String str){
        // Algorithm for decoding the input string into a list of strings
        // We first access each length from the first half and store it into array of lengths
        // Once we have done that, we access the first character that comes after the delimeter to access our concatenated string, then keep retrieving the same amount of characters each length from our array of lengths represent, this way we are retrieving individual strings. For each string retrieved, store it into our list of strings. 
        // We initialise index i, keep moving it forward manually which gives us more control instead of looping through some condition on our encoded string
        int i=0;
        // Initialize the array of lengths, more precisely an array list, since we dont know the size 
        List<Integer> lengths = new ArrayList<>();
        List<String> result = new ArrayList<>();
        // Keep moving forward as long as we haven't reached the delimeter
        while(str.charAt(i) != '#'){
            //Keep moving forward as long as we dont come across a comma ","
            StringBuilder sb = new StringBuilder();
            while(str.charAt(i) != ','){
                sb.append(str.charAt(i));
                i++;
            }
            lengths.add(Integer.parseInt(sb.toString()));
            i++;
        }
        i++;     
        // Now access the array of lengths
        // for each length accessed, add the substring from i till i+length into our list, this will be our individual string being added into our result list
        // then make i go to i + length
        for(int length: lengths){
            result.add(str.substring(i, i+length));
            i = i+length;
        }

        return result;   
    }
}
