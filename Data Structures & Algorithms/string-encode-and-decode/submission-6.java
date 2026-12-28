class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s: strs) {
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        int i=0;
        List<String> result = new ArrayList<>();
        while (i < str.length()) {
            int j=i;
            while (str.charAt(j) != '#') {
                j++;
            }
            Integer size = Integer.parseInt(str.substring(i, j));

            String s = str.substring(j+1, j+1+size);
            result.add(s);

            i=j+1+size;
        }
        return result;
    }
}

// 5#Hello5#World
