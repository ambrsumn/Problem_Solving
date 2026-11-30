class Solution {
    public int removeDuplicates(int[] nums) {
        
        Set<Integer> st = new TreeSet<>();

        for(int it : nums)st.add(it);
        int i=0;
        for(Integer it : st)
        {
            nums[i] = it;
            i++;
        }

        return i;
    }
}