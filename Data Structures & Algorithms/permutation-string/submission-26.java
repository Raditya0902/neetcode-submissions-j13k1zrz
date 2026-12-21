class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        if(n > m) return false;
        int[] diff = new int[26];
        for(int i = 0; i < n; i++){
            diff[s1.charAt(i) - 'a']++;
            diff[s2.charAt(i) - 'a']--;
        }

        int zeroCount = 0;
        for(int d: diff) if(d == 0) zeroCount++;

        if(zeroCount == 26) return true;

        for(int r = n; r < m; r++){
            int inIdx = s2.charAt(r) - 'a';
            diff[inIdx]--;
            if(diff[inIdx] == -1) zeroCount--;
            if(diff[inIdx] == 0) zeroCount++;

            int outIdx = s2.charAt(r - n) - 'a';
            diff[outIdx]++;
            if(diff[outIdx] == +1) zeroCount--;
            if(diff[outIdx] == 0) zeroCount++;

            if(zeroCount == 26) return true;
        }
        return false;
    }
}
