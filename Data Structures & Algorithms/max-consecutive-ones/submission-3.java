class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0, best = 0;
        for (int n : nums) {
            if (n == 1) {
                count++;
            } else {
                if (count > best) best = count;
                count = 0;
            }
        }
        return count > best ? count : best;
    }
}