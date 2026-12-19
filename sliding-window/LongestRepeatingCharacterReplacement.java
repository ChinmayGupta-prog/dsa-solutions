// LeetCode 424 - Longest Repeating Character Replacement (Medium)
// Pattern: Variable-size sliding window + max frequency count
// Idea: window is valid while (window length - count of most frequent letter) <= k
// Time: O(n)  Space: O(1) (26-letter count array)


class LongestRepeatingCharacterReplacement. {
    public int characterReplacement(String s, int k) {
        int maxLen=0;
        int hash[]=new int[26];
        int maxF = 0;
        int l =0,r=0;
        while(r<s.length()){
            hash[s.charAt(r)-'A']++;
            maxF = Math.max(maxF,hash[s.charAt(r)-'A']);

    
            if((r-l+1)-maxF>k){
                hash[s.charAt(l)-'A']--;
                l++;
            }
            if((r-l+1)-maxF<=k)
                maxLen = Math.max(maxLen,r-l+1);
            r++;
        }
        return maxLen;
    }
}
