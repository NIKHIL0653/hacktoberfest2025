class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // sorted means binary search should come to mind to "find the value"
        int n = numbers.length;
        int low = 0;
        int high = n-1;

        while(low <= high){
            if(numbers[low] + numbers[high] > target){
                high--;
            }
            else if(numbers[low] + numbers[high] < target){
                low++;
            }
            else{
                return new int[]{low+1, high+1};
            }
        }
        return null;
    }
}
