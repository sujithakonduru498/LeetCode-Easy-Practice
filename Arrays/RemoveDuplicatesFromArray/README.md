Given an integer array "nums" sorted in non-descreasing order, remove the duplicates in-place such that each unique element appears only once. The relative order of the elements should be kept the same.

Considerthe number of unique elements in "nums" to be "k". After removing duplicates, return the number of unique elements k.

The first 'k' elements of 'nums' should contain the unique numbers in sorted order. The remaining elements beyond index 'k-1' can be ignored.

Example-1:
Input: nums = [1,1,2]
Output: 2, nums=[1,2, _]
Explination: i) Your function should return k=2, with the first 2 elements of nums being 1 and 2 respectivley.
ii) It doesnot matter what you leave beyond the returned k(hence they are underscores).

Example-2:
Input: nums = [0, 0, 1, 1, 1, 2, 2, 3, 3, 4]
Output: 5, nums=[0, 1, 2, 3, 4, _, _, _, _]
Explination: Your function should return k=5, with the first five elements of nums being 0, 1, 2, 3, 4 respectively.

Constraints:
1) 1<=nums.length <=3*10^4
2) -100 <= nums[i] <= 100
3) nums is stored in non-decreasing order.