import java.util.Scanner;
	public class LabTask1 {
		public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
	int computerChoice = (int)(Math.random() * 3);
	System.out.print("Enter your integer: 0 for scissor, 1 for rock, 2 for paper: ");
		int userChoice = sc.nextInt();
	
	if (computerChoice == 0) {
	 	System.out.print("The computer chose scissor."); }
    else if (computerChoice == 1) {
		System.out.print("The computer chose rock."); }
    else {
		System.out.print("The computer chose paper."); }

    if (userChoice == 0) {
	 	System.out.print(" You chose scissor.");}
    else if (userChoice == 1) {
	 	System.out.print(" You chose rock."); }
    else {
		System.out.print(" You chose paper."); }

	if (userChoice == computerChoice) {
		System.out.print(" It's a draw!"); }
	else if (userChoice == 0 && computerChoice == 2 || userChoice == 1 && computerChoice == 0 || userChoice == 2 && computerChoice == 1) {
		System.out.print(" You Won."); }
	else {
		System.out.print(" You Lose."); }
			sc.close();
		}
	}
	

	



	