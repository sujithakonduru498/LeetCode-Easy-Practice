package Arrays.RemoveDuplicatesFromArray;

public class RemoveDuplicatesSolution
{
  
  private static int removeDuplicatesSol1(int[] nums)
  {
    int i=0;
    for(int j=1; j<nums.length; j++)
    {
        if(nums[j] != nums[i])
        {
            i++;
            nums[i] = nums[j];
           
        }
    }
    return i+1;
  }

  private static int removeDuplicatesSol2(int[] nums)
  {
    int duplicateIndex = 0;
    for(int i = 1; i< nums.length; i++)
    {
        if(nums[i] != nums[duplicateIndex])
            nums[++duplicateIndex] = nums[i];
    }
    return duplicateIndex+1;
  }

  public static void main(String args[])
  {
    int sol1_1Result = removeDuplicatesSol1(new int [] {1,1,2});
    System.out.println("sol1_1Result :: "+sol1_1Result);
    int sol2_1Result = removeDuplicatesSol2(new int [] {1,1,2});
    System.out.println("sol2_1Result :: "+sol2_1Result);

    int sol1_2Result = removeDuplicatesSol1(new int [] {0,0,1,1,1,2,2,3,3,4});
    System.out.println("sol1_2Result :: "+sol1_2Result);
    int sol2_2Result = removeDuplicatesSol2(new int [] {0,0,1,1,1,2,2,3,3,4});
    System.out.println("sol2_2Result :: "+ sol2_2Result);

    int sol1_3Result = removeDuplicatesSol1(new int [] {1,2,3,6,8,9});
    System.out.println("sol1_3Result :: "+sol1_3Result);
    int sol2_3Result = removeDuplicatesSol2(new int [] {1,2,3,6,8,9});
    System.out.println("sol2_3Result :: "+ sol2_3Result);
  }

}