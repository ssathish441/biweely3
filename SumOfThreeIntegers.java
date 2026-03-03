package bi_weekly_test_three;

import java.util.Arrays;

public class SumOfThreeIntegers {

	private static int sumOfIntegers(int[] nums, int target) {

        Arrays.sort(nums);  
        int n = nums.length;
        int sum = nums[0] + nums[1] + nums[2]; 

        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                int current = nums[i] + nums[left] + nums[right];

                
                if (Math.abs(current - target) < Math.abs(sum - target)) {
                    sum = current;
                }

                
                if (current < target) {
                    left++;
                } else if (current > target) {
                    right--;
                } else {
                    
                    return current;
                }
            }
        }
        return sum;

	}
	


	public static void main(String[] args) {

		int[] num= {-1,2,1,-4,6,5}; //7,6,4,3,1
		
		int target=7;
		int profit=sumOfIntegers(num, target);
		
		System.out.println("Sum is: "+ profit);

	}

	
}
