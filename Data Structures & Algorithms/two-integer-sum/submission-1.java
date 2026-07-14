class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> n=new HashMap<>();
        int current,diff;
        for(int i=0;i<nums.length;i++){
            current=nums[i];
            diff=target-current;
            if(n.containsKey(diff))
            {return new int[]{n.get(diff),i}; }
            else{n.put(current,i);}
        }return new int[]{};
    }
}