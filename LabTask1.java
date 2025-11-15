import java.util.Scanner;

	public class LabTask1 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);

        System.out.println("Enter integers(last integer must be 0): ");
        int num = sc.nextInt();
        int max = num;
        int index = 1;
        int count = 1;
        while (num != 0) {
            num = sc.nextInt();
            count++;
            if (num != 0 && num > max) {
                max = num;
                index = count;
            }
        }
        System.out.println("Index of maximum number is: " + index);
    }
}
