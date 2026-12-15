Given an integer array "nums" and an integer "val",remove all occurances of val in nums in-place.
The order of the elements may be changed. Then return the number of elements in nums which are not equal to 'val'.

Change the array nums such that the first k elements of nums contain the elements which are not equal to val. The remaining elements of nums are not important as well as the size of nums.

Return k.

Example1: 
Input: nums=[3,2,2,3], valu=3
Output: 2, nums=[2,2,_,_]

Example2:
Input: nums=[0,1,2,2,3,0,4,2], val=2
Output: 5, nums=[0,1,3,0,4,_,_,_]

Constraints:
i) 0 <= nums.length <=100
ii) 0 <= nums[i] <= 50
iii) 0 <= val <= 100