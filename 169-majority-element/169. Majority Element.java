import java.util.*;
import java.io.*;

class Solution {
    public int majorityElement(int[] nums) {

        int req = (nums.length/2)+1;

        Map<Integer, Integer> mpp = new HashMap<>();

        for(int it : nums)mpp.put(it, mpp.getOrDefault(it, 0)+1);
        // System.out.println(req);
        // System.out.println(mpp);
        
        for(Integer it : mpp.keySet())if(mpp.get(it) >= req)return it;

        return -1;
    }
}
