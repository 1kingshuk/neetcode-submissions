class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMap = new HashMap<>();
        
        for (String str : strs) {
            int[] count = new int[26];
            for(char c : str.toCharArray()) {
                count[c-'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for(int i=0; i<26; i++) {
                sb.append("#").append(count[i]);
            }
            anagramMap.putIfAbsent(sb.toString(), new ArrayList<>());
            anagramMap.get(sb.toString()).add(str);
        }
        return new ArrayList<>(anagramMap.values());
    }
}
