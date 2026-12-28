class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        if (s.length() == 0) return 0;
        int maxVal = 0;
        int j = 0;
        for (int i=0; i<s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                j = Math.max(j, map.get(s.charAt(i))+1);                
            }
            map.put(s.charAt(i), i);
            maxVal = Math.max(maxVal, i - j + 1);
        }
        return maxVal;
    }
}
