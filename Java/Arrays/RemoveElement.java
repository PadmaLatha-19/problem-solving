// remove the value given from the array
//ex:
//nums = [3,2,2,3]
//ans:[2 , 2]

class Solution {
    public int removeElement(int[] nums, int val) {
        int k=0;
        for(int i=0; i<nums.length;i++){
            if(nums[i]!=val){
                nums[k]= nums[i];
                k++;
            }
        }
        return k;
    }
}
