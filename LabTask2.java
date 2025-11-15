import java.util.Scanner;

	public class LabTask2 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);

        System.out.println("Enter integers(Last integer must be 0): ");
        int num = sc.nextInt();
        int count = 0;
        while (num != 0) {
            if (num % 2 == 0)
                count++;
            num = sc.nextInt();
        }
        System.out.println("Number of even elements: " + count);
    }
}
