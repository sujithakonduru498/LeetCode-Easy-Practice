package Arrays.SearchInsertPosition;

public class SearchInsertPosition
{

    private static int searchInsertPosition(int [] nums, int target)
    {
        int start=0;
        int end=nums.length-1;
        while(start <= end)
        {
            int mid = start+(end-start)/2;
            if(nums[mid] == target)
                return mid;
            else if(nums[mid]>target)
                end=mid-1;
            else
                start=mid+1;
        }
        return start;
    }

    public static void main(String args[])
    {
        int result1 = searchInsertPosition(new int[] {1,3,5,6}, 5);

        int result2 = searchInsertPosition(new int[] {1,3,5,6}, 2);

        int result3 = searchInsertPosition(new int[] {1,3,5,6}, 7);

        System.out.println("result1 :: "+result1);
        System.out.println("result2 :: "+result2);
        System.out.println("result3 :: "+result3);
    }
}