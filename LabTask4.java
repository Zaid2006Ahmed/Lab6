import java.util.Scanner;

	public class LabTask4 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);

        	char choice;
        do {
            System.out.println("Enter pattern number (1-5): ");
            int n = sc.nextInt();
            switch (n) {
                case 1:
                    for (int i = 1; i <= 4; i++) {
                        for (int j = 1; j <= 10; j++) {
                            System.out.print("*"); }
                        System.out.println();
                    }
                    break;
                case 2:
                    for (int i = 1; i <= 5; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*"); }
                        System.out.println();
                    }
                    break;
                case 3:   
                    for (int i = 1; i <= 5; i++) {
                        for (int j = 1; j <= 5 - i; j++) {
                            System.out.print(" "); }
		    	for (int j = 1; j <= i; j++) {
                            System.out.print("*"); }

                        System.out.println();
                    }
                    break;
                case 4:  
                    for (int i = 1; i <= 5; i++) {
                        for (int j = 1; j <= 5 - i; j++) {
			    System.out.print(" "); }
			for (int j = 1; j <= 2 * i - 1; j++) {
			    System.out.print("*"); }
                        System.out.println();
                    }
                    break;
                case 5:   
                    for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5 - i; j++) {
			    System.out.print(" "); } 
                        for (int j = 1; j <= 2 * i - 1; j++) {
                            System.out.print(i); }
                        System.out.println(); }
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("Press C to continue and any other letter to exit: ");
            choice = sc.next().charAt(0);
        } while (choice == 'c' || choice == 'C');
    } }

