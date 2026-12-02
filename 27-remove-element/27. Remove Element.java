import java.util.*;
import java.io.*;
import java.lang.reflect.Array;

class Solution {
    public int removeElement(int[] nums, int val) {

        int n = nums.length;
        int count = 0;
        for(int i=0; i<n; i++)
        {
            if(nums[i] == val)
            {
                nums[i] = Integer.MAX_VALUE;
                count++;
            }
        }

        Arrays.sort(nums);
        return n - count;
        
    }
}
