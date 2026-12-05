class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> countMap = new HashMap<>();

        for (int i=0; i<s.length(); i++) {
            char cS = s.charAt(i);
            char cT = t.charAt(i);

            countMap.put(cS, countMap.getOrDefault(cS, 0) + 1);
            countMap.put(cT, countMap.getOrDefault(cT, 0) - 1);
        }

        for (int count : countMap.values()) {
            if (count!=0) {
                return false;
            }
        }

        return true;
    }
}
