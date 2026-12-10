class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> idx = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            idx.put(nums[i],i);
        }

        for(int[] op : operations){
            int i = idx.remove(op[0]);
            nums[i] = op[1];
            idx.put(op[1],i);
        }

        return nums;
    }
}