package Array;

public class reverseelement {
    public static void revArray(int[] nums){
        int l=0;
        int r=nums.length-1;
        while(l<r){
        int temp=nums[1];
        nums[l]=nums[r];
        nums[r]=temp;
        l++;r--;
        }
    }
    public static void main(String[] args){
        int nums[]={2,4,7,8,9};
        revArray(nums);
        System.out.println("After reversing:");
        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]+"");
        }
    }
}
