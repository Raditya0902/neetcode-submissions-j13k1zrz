class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int maxFreq = 0;
        for(int x: nums){
            map.put(x, map.getOrDefault(x, 0) + 1);
            maxFreq = Math.max(maxFreq, map.get(x));
        }
        
        ArrayList<Integer>[] buckets = new ArrayList[maxFreq + 1];
        
        for(int key: map.keySet()){
            int val = map.get(key);
            if(buckets[val] == null) buckets[val] = new ArrayList<>();
            buckets[val].add(key);
        }

        int[] res = new int[k];
        int idx = 0;

        for(int i = buckets.length - 1; i >= 1; i--){
            if(buckets[i] != null){
                for(int x = 0; x < buckets[i].size(); x++){
                    if(idx == k) return res;
                    res[idx++] = buckets[i].get(x);
                }
            }
        }
        return res;
    }
}
