import java.util.Scanner;
	public class LabTask6 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);

        	double price = 99;
        System.out.print("Enter the number of packages purchased: ");
        	int quantity = sc.nextInt();

        	double discountRate = 0;

        if (quantity >= 10 && quantity <= 19) {
            	discountRate = 0.20; }
        else if (quantity >= 20 && quantity <= 49) {
            	discountRate = 0.30; }
        else if (quantity >= 50 && quantity <= 99) {
            	discountRate = 0.40; }
        else if (quantity >= 100) {
            	discountRate = 0.50; }
        
	double totalBeforeDiscount = quantity * price;
        double discountAmount = totalBeforeDiscount * discountRate;
        double totalAfterDiscount = totalBeforeDiscount - discountAmount;

        System.out.printf("Discount amount: $%.2f%n", discountAmount);
        System.out.printf("Total amount after discount: $%.2f%n", totalAfterDiscount);
       }
   }
