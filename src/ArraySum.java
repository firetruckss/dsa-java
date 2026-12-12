public class ArraySum {
    public static void main(String[] args) {
        int[] nums = {4, 2, 9, 1, 7};
        int sum = 0;

        for (int x : nums) {
            sum = sum + x;
        }

        System.out.println("Sum = " + sum);
        int max = nums[0];
        for (int x : nums) {
            if (x > max) {
                max = x;
            }
        }
        System.out.println("Max = " + max);
    }
}