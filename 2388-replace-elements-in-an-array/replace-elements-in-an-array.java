class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        int n=nums.length;
        HashMap<Integer,Integer>hs=new HashMap<>();
        for(int i=0;i<n;i++){
            hs.put(nums[i],i);
        }
        int m=op.length;
        for(int i[]:op){
            int a=i[0];
            int b=i[1];
            int ind=hs.get(a);
            nums[ind]=b;
            hs.remove(a);
            hs.put(b,ind);
        }
        
        return nums;
    }
}