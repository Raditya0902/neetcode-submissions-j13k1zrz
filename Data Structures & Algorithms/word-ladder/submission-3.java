class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if(!wordSet.contains(endWord)) return 0;
        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        wordSet.remove(beginWord);
        int length = 1;
        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0; i < size; i++){
                String word = q.poll();
                if(word.equals(endWord)) return length;
                char chs[] = word.toCharArray();
                for(int pos = 0; pos < chs.length; pos++){
                    char ori = chs[pos];
                    for(char c = 'a'; c <= 'z'; c++){
                        if(c == ori) continue;
                        chs[pos] = c;
                        String next = new String(chs);
                        if(wordSet.contains(next)){
                            wordSet.remove(next);
                            q.offer(next);
                        }
                    }
                    chs[pos] = ori;
                }
            }
            length++;
        }
        return 0;
    }
}
