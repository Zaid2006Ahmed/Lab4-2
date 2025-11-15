import java.util.Scanner;
	public class LabTask4 {
		public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

	System.out.print("Enter your Years of service: ");
		int yearsOfService = sc.nextInt();
	if (yearsOfService < 3) {
		System.out.print("Not eligible for a bonus."); }
	else {
		System.out.print("Enter your perfomance rating(1, 2, or 3): ");
			int rating = sc.nextInt();
	if (rating == 3)
		System.out.print("Bonus: $10000");
	else if (rating == 2)
		System.out.print("Bonus: $5000");
	else if (rating == 1)
		System.out.print("Bonus: $2000");
	else
		System.out.print("Invalid rating! Please enter 1, 2, or 3."); }

		sc.close();
	}
   }