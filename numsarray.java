import java.util.*;
class numsarray
{
    public static int evenArraySum(int nums[])
    {
        int sum=0;
        for(int ele:nums){
            if(ele%2==0){
                sum+=ele;
            }
        }
         return sum;
    }
    public static void main(String args[])
    {
        int[] nums={4,9,12,35,22,14};
        System.out.println("The even sum is "+evenArraySum(nums));
    }
}