import java.util.*;
import java.io.*;

class Solution {
    public int removeDuplicates(int[] nums) {

        int curr = nums[0];
        int n = nums.length;
        int count=1;

        for(int i=1; i<n; i++)
        {
            if(nums[i] == curr)
            {
                if(count == 2)nums[i] = Integer.MAX_VALUE;
                else count++;
            }
            else 
            {
                curr = nums[i];
                count = 1;
            }
        }

        Arrays.sort(nums);

        int i=0;

        for(int it : nums)
        {
            if(it != Integer.MAX_VALUE)i++;
            else break;
        }

        return i;
    }
}
