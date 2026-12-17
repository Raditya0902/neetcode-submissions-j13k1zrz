class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int max = 0;
        for(int num: nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
            max = Math.max(max, map.get(num));
        }

        List<Integer>[] buckets = new ArrayList[max + 1];
        for(int key: map.keySet()){
            int val = map.get(key);
            if(buckets[val] == null){
                buckets[val] = new ArrayList<>();
            }
            buckets[val].add(key);
        }

        int[] res = new int[k];
        int idx = 0;
        for(int i = max; i >= 1; i--){
            if(buckets[i] != null){
                if(idx == k) return res;
                for(int num: buckets[i]){
                    res[idx++] = num;
                }
            }
        }

        return res;
    }
}
