package Arrays;

public class SumPairPresentOrNot {
    public static void main(String[] args) {
        int[] nums={1,3,7,11,14,16,20};
        int target=50;
//        for(int i=0;i<nums.length-1;i++){
//            for(int j=i+1;j<nums.length;j++){
//                if(nums[i]+nums[j]==target){
//                    System.out.println("present");
//                    return;
//                }
//            }
//        }
        int left=0;
        int right=nums.length-1;
        while (left<right){
            if(nums[left]+nums[right]<target){
                left++;
            } else if (nums[left]+nums[right]>target) {
                right--;
            }else {
                System.out.println("pair is present");
                return;
            }
        }
        System.out.println("not present");
    }
}
