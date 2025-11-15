import java.util.Scanner;
	public class LabTask5 {
		public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
	System.out.print("Enter the weight of the package(pounds): ");
		double weightOfPackage = sc.nextDouble();

	if (weightOfPackage <= 2) {
		System.out.print("The shipping charges are $1.10."); }
	else if (weightOfPackage <= 6) {
		System.out.print("The shipping charges are $2.20."); }
	else if (weightOfPackage <= 10) {
		System.out.print("The shipping charges are $3.70."); }
	else {
		System.out.print("The shipping charges are $3.80."); }

		sc.close();
	}
    }



