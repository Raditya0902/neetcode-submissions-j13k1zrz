class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        Map<String, String> emailToName = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        for(List<String> acc: accounts){
            String name = acc.get(0);
            for(int i = 1; i < acc.size(); i++){
                String email = acc.get(i);
                emailToName.put(email, name);
                parent.putIfAbsent(email, email);
                union(parent, acc.get(1), email);
            }
        }

        Map<String, TreeSet<String>> groups = new HashMap<>();
        for(String email: emailToName.keySet()){
            String root = find(parent, email);
            groups.computeIfAbsent(root, k-> new TreeSet<>()).add(email);
        }

        List<List<String>> res = new ArrayList<>();
        for(Map.Entry<String, TreeSet<String>> entry: groups.entrySet()){
            List<String> merged = new ArrayList<>();
            merged.add(emailToName.get(entry.getKey()));
            merged.addAll(entry.getValue());
            res.add(merged);
        }

        return res;
    }

    String find(Map<String, String> parent, String x){
        if(!parent.get(x).equals(x)){
            parent.put(x, find(parent, parent.get(x)));
        }
        return parent.get(x);
    }

    void union(Map<String, String> parent, String a, String b){
        String ra = find(parent, a), rb = find(parent, b);
        if(!ra.equals(rb)) parent.put(rb, ra);
    }

}