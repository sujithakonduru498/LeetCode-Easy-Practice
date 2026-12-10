import java.util.HashMap;
import java.util.Map;

class TwoSum {

    //using Brute Force
    private static int[] twoSum(int[] nums, int target)
    {
        for(int i=0; i<nums.length; i++)
            {
            for(int j=i; j<nums.length; j++)
                {
                    if(nums[i]+nums[j] == target)
                        return new int [] {i,j};
                }
            }
        return new int[] {};
    }
    
    public static void main(String[] args) {
        int[] result = twoSum(new int[]{3,4,7,2}, 5);
       
        System.out.println("printResult method called :: ");
        printResult(result, 5);

         int[] result1 = twoSum(new int[]{1,4,7,2}, 5);
        System.out.println("printResult method called :: ");
        printResult(result1, 5);

          int[] result2 = twoSum(new int[]{1,4,7,2}, 20);
       System.out.println("printResult method called :: ");
        printResult(result2, 20);
    }

    private static void printResult(int[] resultArray, int target)
{
    if(resultArray.length>0)
    {
        System.out.println("indices of added numbers for target :: "+target);
        for(int i=0; i<resultArray.length; i++)
        {
             System.out.println("resultArray[" +i+"] :: "+resultArray[i]);
        }
    }
    else
    {
        System.out.println("None of the elements addition matching with target :: "+target);
}
}
}

