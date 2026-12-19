// LeetCode 1004 - Max Consecutive Ones III (Medium)
// Pattern: Variable-size sliding window + count of zeros
// Idea: window is valid while zeros inside it <= k; if zeros > k, move left pointer
// Time: O(n)  Space: O(1)

class MaxConsecutiveOnesIII {
    public int longestOnes(int[] nums, int k) {
        int maxLen =0;int l=0;
        int zeros =0;
        for(int r=0;r<nums.length;r++){
            if(nums[r]==0)
                zeros++;
            if(zeros>k){
               if(nums[l]==0)
                    zeros--;
                l++;
            }
            if(zeros<=k)
                maxLen = Math.max(maxLen,r-l+1);

        }
        return maxLen;
    }
}
