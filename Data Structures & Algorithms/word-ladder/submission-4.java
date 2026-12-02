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
            for(int s = 0; s < size; s++){
                String curr = q.poll();
                if(curr.equals(endWord)) return length;
                char[] chars = curr.toCharArray();
                for(int pos = 0; pos < chars.length; pos++){
                    char ori = chars[pos];
                    for(char c = 'a'; c <= 'z'; c++){
                        if(c == ori) continue;
                        chars[pos] = c;
                        String next = new String(chars);
                        if(wordSet.contains(next)){
                            wordSet.remove(next);
                            q.offer(next);
                        }
                    }
                    chars[pos] = ori;
                }
            }
            length++;
        }

        return 0;
    }
}
