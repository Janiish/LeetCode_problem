import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valToIndex = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            valToIndex.put(nums[i], i);
        }

        for (int[] op : operations) {
            int idx = valToIndex.remove(op[0]);
            nums[idx] = op[1];
            valToIndex.put(op[1], idx);
        }

        return nums;
    }
}