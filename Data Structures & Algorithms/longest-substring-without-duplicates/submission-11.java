class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0, l = 0, r = 0;
        Set<Character> set = new HashSet<>();
        for(; r < s.length(); r++){
            while(set.contains(s.charAt(r))){
                set.remove(s.charAt(l++));
            }
            set.add(s.charAt(r));
            max = Math.max(max, r - l + 1);
        }
        return max;
    }
}
