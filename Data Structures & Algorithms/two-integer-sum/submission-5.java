class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numMap = new HashMap<>();
        for (int i=0; i<nums.length; i++) {
            int diff = target - nums[i];
            if (numMap.containsKey(diff)) {
                int[] indices = new int[2];
                indices[0] = Math.min(i, numMap.get(diff));
                indices[1] = Math.max(i, numMap.get(diff));
                return indices;
            } else {
                numMap.put(nums[i], i);
            }
        }
        return new int[2];
    }
}
