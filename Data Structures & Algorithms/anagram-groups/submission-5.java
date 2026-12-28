class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s: strs) {
            int[] arr = new int[26];
            for (Character c: s.toCharArray()) {
                arr[c-'a']++;
            }
            StringBuilder sb = new StringBuilder();
            for (int i=0; i<26; i++)
                sb.append(arr[i]+"#");
            map.computeIfAbsent(sb.toString(), k -> new ArrayList<>());
            map.get(sb.toString()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
