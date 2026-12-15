package Arrays.RemoveElement;

public class RemoveElement {

    private static int removeElementSol1(int[] nums, int val)
    {
        int i=0;
        for(int j=0; j<nums.length; j++)
        {
            if(nums[j]!=val)
            {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
        }
        return i;
    }

    private static int removeElementSol2(int[] nums, int val) {
        int frqCount = 0;
        for (int i = 0; i < nums.length; i++) {
            nums[i - frqCount] = nums[i];
            if (nums[i] == val)
                frqCount++;
        }
        return nums.length - frqCount;
    }

    public static void main(String args[]) {
        int resultSol1_1 = removeElementSol1(new int[] { 3, 2, 2, 3 }, 3);
        int resultSol2_1 = removeElementSol2(new int[] { 3, 2, 2, 3 }, 3);
        int resultSol1_2 = removeElementSol1(new int[] { 0, 1, 2, 2, 3, 0, 4, 2 }, 2);
        int resultSol2_2 = removeElementSol2(new int[] { 0, 1, 2, 2, 3, 0, 4, 2 }, 2);

        System.out.println("resultSol1_1 :: " + resultSol1_1);
        System.out.println("resultSol2_1 :: " + resultSol2_1);
        System.out.println("resultSol1_2 :: " + resultSol1_2);
        System.out.println("resultSol2_2 :: " + resultSol2_2);
    }
}
