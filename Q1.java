import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] nums = new int[6];
        
        System.out.print("Enter 6 numbers: ");
        for (int i = 0; i < 6; i++) {
            nums[i] = s.nextInt();
        }
        
        System.out.print("Reverse: ");
        for (int i = nums.length - 1; i >= 0; i--) {
            System.out.print(nums[i] + (i == 0 ? "" : " "));
        }
        System.out.println();
        
        int sumEven = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                sumEven += nums[i];
            }
        }
        System.out.println("Sum of even numbers: " + sumEven);
        
        int countGreater = 0;
        int firstNum = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > firstNum) {
                countGreater++;
            }
        }
        System.out.println("Greater than the first number: " + countGreater);
    }
}
