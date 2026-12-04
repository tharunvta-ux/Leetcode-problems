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
    int index=0;
    public TreeNode solve(int []preorder,int left,int right)
    {
        if(left>right)
        {
            return null;
        }
        TreeNode root=new TreeNode(preorder[index]);
        int mid=m.get(root.val);
        index++;
        root.left=solve(preorder,left,mid-1);
        root.right=solve(preorder,mid+1,right);
        return root;
            }
    Map<Integer,Integer>m=new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++)
        {
            m.put(inorder[i],i);
        }
        TreeNode root=solve(preorder,0,inorder.length-1);
     return root;   
    }
}