class Solution {
    public int[] rearrangeArray(int[] nums) {
        List<Integer> l1=new ArrayList<>();
        List<Integer> l2=new ArrayList<>();
        for(int i:nums){
            if(i>0){
                l1.add(i);
            }else{
                l2.add(i);
            }
        }
        int index=0;
        int idx1=0;
        int idx2=0;
        while(idx1<l1.size() && idx2<l2.size()){
          nums[index++]=l1.get(idx1++);
          nums[index++]=l2.get(idx2++);
        }
        return nums;
    }
}