public class Search_Insert {
    
    public static void main(String[] args) {
        int nums[] = {1,3,5,6}, target = 2;
        System.out.println("Insert postition: " + searchInsert(nums, target));
    }

    public static int searchInsert(int[] nums, int target) {
        // brute force
        // int n = nums.length;
        // if(nums[0] == target) return 0;
        // for(int i=1; i<n; i++) {
        //     if(nums[i] == target || nums[i-1] < target && nums[i] > target) return i;
        // }
        // return (nums[n-1]<target) ? n : 0;

        // optimal solution
        int n = nums.length, left = 0, right = n-1;
        while(left<=right) {
            int mid = left+(right-left)/2;
            if(nums[mid] == target) return mid;
            else if(target<nums[mid]) right = mid - 1;
            else left = mid + 1;
        }
        return left;
    }
}