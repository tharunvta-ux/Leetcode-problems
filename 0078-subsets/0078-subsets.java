class Solution {
   int []used;
   List<List<Integer>>l=new ArrayList<>();
   public void solve(int index,int []nums,ArrayList<Integer>li )
   {
    if(index==nums.length)
    {
        l.add(new ArrayList<>(li));
        return;
    }
    
        used[index]=1;
        li.add(nums[index]);
        solve(index+1,nums,li);
        li.remove(li.size()-1);
        solve(index+1,nums,li);
    
    
   }
    public List<List<Integer>> subsets(int[] nums) {
        used=new int[nums.length];
        solve(0,nums,new ArrayList<>());
        return l;
    }
}