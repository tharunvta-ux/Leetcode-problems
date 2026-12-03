class Solution {
    public int[] nextGreaterElement(int[] n1, int[] n2) {
        int []ans=new int[n1.length];
        Arrays.fill(ans,-1);
        for(int i=0;i<n1.length;i++)
        {
            int curr=n1[i];
            int found=0;
            int mark=0;
            for(int j=0;j<n2.length;j++)
            {
             
                if(n2[j]==curr)
                {
                     found=1;
                }
                if(n2[j]>curr && found==1)
                {
                 
                    ans[i]=n2[j];
                    
                    break;
                }

            }
            
        }
        return ans;
    }
}