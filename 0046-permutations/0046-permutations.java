class Solution {
    List<List<Integer>>result =new ArrayList<>();
    public  void bfs(int [] nums , int []used , ArrayList<Integer> l)
    {
        if(l.size()==nums.length)
        {
            result.add(new ArrayList<>(l));
            return;
        }

        for(int i=0;i<nums.length;i++)
        {
            if(used[i]==0)
            {
                used[i]=1;
                l.add(nums[i]);
                bfs(nums,used,l);
                l.remove(l.size()-1);
                used[i]=0;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
            int []used =new int [nums.length];
            bfs(nums,used,new ArrayList<>());
            return result;
    }
}