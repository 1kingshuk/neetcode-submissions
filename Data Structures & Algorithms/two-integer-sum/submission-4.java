class Solution {
    public int[] twoSum(int[] nums, int target) {
       Map<Integer, Integer> numMap = new HashMap<>();
       int[] res = new int[2];
       for (int i=0; i<nums.length; i++) {
        int other = target - nums[i];
        if (numMap.containsKey(other)) {
            res[0]=Math.min(i,numMap.get(other));
            res[1]=Math.max(i,numMap.get(other));
            return res;
        } else {
            numMap.put(nums[i], i);
        }
       }
       return res;
    }
}
