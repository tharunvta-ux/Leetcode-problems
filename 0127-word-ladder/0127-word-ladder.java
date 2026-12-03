class Solution {
    class pair
    {
        String word;
        int count;
        public pair(String word,int count)
        {
            this.word=word;
            this.count=count;
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String>s=new HashSet<>();
        for(String sp:wordList)
        {
            s.add(sp);
        }
        Queue<pair>q=new LinkedList<>();
        q.add(new pair(beginWord,1));
        while(!q.isEmpty())
        {
            pair node=q.poll();
            String comp=node.word;
            if(comp.equals(endWord))
            {
                return node.count;
            }
            for(int i=0;i<comp.length();i++)
            {
                
                char []c=comp.toCharArray();
                
                for(char ch='a';ch<='z';ch++)
                {
                    c[i]=ch;
                     String result=new String(c);
                     if(s.contains(result))
                         {
                    q.add(new pair(result,node.count+1));
                    s.remove(result);
                        }
                }

            }
            
        }
        return 0;
    }
}