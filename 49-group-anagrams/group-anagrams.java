class Solution {
    private String sortStr(String str) {
        int[] count = new int['z' - 'a' + 1];
        for(int i = 0; i < str.length(); i++)
            count[str.charAt(i) - 'a']++;
        
        StringBuilder sb = new StringBuilder();
        for(char i = 'a'; i <= 'z'; i++)
            while(count[i - 'a']-- > 0)
                sb.append(i);

        return sb.toString();
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String str : strs) 
            map.computeIfAbsent(sortStr(str), _ -> new ArrayList<>()).add(str);
            
        return new ArrayList<>(map.values());
    }
}