import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();
        
        // 1. Count the frequency of each string
        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }
        
        // 2. Iterate in original order to find the kth distinct string
        for (String s : arr) {
            if (freq.get(s) == 1) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }
        
        return "";
    }
}