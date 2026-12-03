/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
 public int findpath(TreeNode root,long sum,int targetSum)
 {
    if(root==null)
    {
        return 0;
    }
    int count=0;
    sum+=root.val;
    if(sum==targetSum)
    {
        count++;
    }
    count+=findpath(root.left,sum,targetSum);
    count+=findpath(root.right,sum,targetSum);
    return count;
 }
    public int pathSum(TreeNode root, int targetSum) {
        if(root==null)
        {
            return 0;
        }
        
        int count=findpath(root,0,targetSum);
        count+=pathSum(root.right,targetSum);
        count+=pathSum(root.left,targetSum);
        return count;

    }
}