import java.util.Scanner;

	public class LabTask5 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);

        System.out.print("Enter year: ");
        	int year = sc.nextInt();
        System.out.print("Enter first day of the year (1=Monday, 2=Tuesday): ");
        	int day = sc.nextInt();

        for (int month = 1; month <= 12; month++) {
            String monthName = " ";
            int daysInMonth = 0;

            if (month == 1) {
		  monthName = "January";
		  daysInMonth = 31; }
            else if (month == 2) {
                monthName = "February";
                if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
                    daysInMonth = 29; }
                else {
	 	    daysInMonth = 28; }
	      }
            else if (month == 3) {
		monthName = "March";
 		daysInMonth = 31; }
            else if (month == 4) {
 		monthName = "April"; 
		daysInMonth = 30; }
            else if (month == 5) { 
		monthName = "May"; 
		daysInMonth = 31; }
            else if (month == 6) { 
		monthName = "June"; 
		daysInMonth = 30; }
            else if (month == 7) { 
		monthName = "July"; 
		daysInMonth = 31; }
            else if (month == 8) { 
		monthName = "August"; 
		daysInMonth = 31; }
            else if (month == 9) { 
		monthName = "September"; 
		daysInMonth = 30; }
            else if (month == 10) { 
		monthName = "October"; 
		daysInMonth = 31; }
            else if (month == 11) { 
		monthName = "November"; 
		daysInMonth = 30; }
            else { 
		monthName = "December"; 
		daysInMonth = 31; }

            System.out.println();
            System.out.println("        " + monthName + " " + year);
            System.out.println("Mo Tu We Th Fr Sa Su");

            for (int i = 1; i < day; i++) {
                System.out.print("   "); }

            for (int date = 1; date <= daysInMonth; date++) {
                System.out.printf("%2d ", date);
                if ((date + day - 1) % 7 == 0)
                    System.out.println();
            }

            System.out.println();
            day = (day + daysInMonth) % 7;
            if (day == 0) day = 7;
        }
		sc.close();
    }
}
