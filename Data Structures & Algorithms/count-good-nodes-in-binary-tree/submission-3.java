class Solution {
    int result = 0;

    public int goodNodes(TreeNode root) {
        if(root==null) return 0;
        compare(root, Integer.MIN_VALUE);
        return result;
    }

    public void compare(TreeNode root, int max){
       if(root == null) return;
       if(root.val>=max) result++;
       max = Math.max(max,root.val);
       compare(root.left,max);
       compare(root.right,max);
       
    }

    
}
