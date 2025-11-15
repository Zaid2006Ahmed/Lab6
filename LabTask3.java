import java.util.Scanner;

	public class LabTask3 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);

        System.out.println("Enter integers(Last integer must be 0): ");
        int previousNum = sc.nextInt();
        int num = sc.nextInt();
        int count = 0;
        while (num != 0) {
            if (num > previousNum)
                count++;
            previousNum = num;
            num = sc.nextInt();
        }
        System.out.println("Number of elements greater than previous: " + count);
    }
}
