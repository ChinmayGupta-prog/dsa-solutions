// LeetCode 904 - Fruit Into Baskets (Medium)
// Pattern: Variable-size sliding window + HashMap of counts
// Idea: window is valid while it has at most 2 fruit types; if 3, shrink from left
// Time: O(n)  Space: O(1) (map holds at most 3 types)

import java.util.HashMap;
import java.util.Map;

class FruitIntoBaskets {
    public int totalFruit(int[] fruits) {
        int maxLen =0;
        int l =0;
        Map<Integer,Integer> unique = new HashMap<>();
        for(int r=0;r<fruits.length;r++){
            unique.put(fruits[r],unique.getOrDefault(fruits[r],0)+1);
            if(unique.size()>2){
                int updated = unique.get(fruits[l])-1;
                unique.put(fruits[l],updated);
                if(unique.get(fruits[l])==0)
                    unique.remove(fruits[l]);
                l++;    
            }
            maxLen = Math.max(maxLen,r-l+1);

        }
        return maxLen;
    }
}
