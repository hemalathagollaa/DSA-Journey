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
    public int minimumOperations(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>(); //t.c=O(nlogn)
        q.add(root);
        int total=0;
        while(!q.isEmpty()){
            int n=q.size();
            int[] arr=new int[n];
            ArrayList<Integer> li=new ArrayList<>();
            HashMap<Integer,Integer> map=new HashMap<>();
            for(int i=0;i<n;i++){
                TreeNode curr=q.poll();
                arr[i]=curr.val;
                map.put(curr.val,i);
                if(curr.left!=null){
                   q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
            }
        int count=0;
        int[] sorted=arr.clone();
        Arrays.sort(sorted);
        for(int i=0;i<n;i++){
            if(arr[i]!=sorted[i]){
                count++;
                int index=map.get(sorted[i]);
                int temp=arr[i];
                arr[i]=arr[index];
                arr[index]=temp;
                map.put(arr[i],i);
                map.put(arr[index],index);
            }
        }
        total+=count;
        }
        return total;
    }
}
