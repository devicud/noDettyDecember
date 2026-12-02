import java.util.Scanner;
	public class DayTwoLunchThree{
		public static void main (String [] args){
			Scanner input = new Scanner (System.in);
			int choice = 0;
			int balance = 1000;
			int depositAmount;
			int withdrawalAmount;
			while (choice != 4){
				System.out.print("\n===Welcome to ATM!===\n1. Deposit\n2. Withdraw\n3. Check Balance\n4. Exit\n\nChoose an Option: ");
				choice = input.nextInt();
				switch (choice){
					case 1: System.out.print("\nHow much do you want to deposit: ");
						depositAmount = input.nextInt();
						balance += depositAmount;
						System.out.println("\nDeposit successful!!");
						break;
					case 2: System.out.print("How much do you want to withdraw: ");
						withdrawalAmount = input.nextInt();
						if (withdrawalAmount<=balance){
							balance -= withdrawalAmount;
							System.out.println("\nWithdrawal Successful!!");
							
							}
						else{
						      System.out.println("\nInsufficient Balance");
						}
							break;
					case 3:	System.out.println("Your balance is "+ balance + " Naira");
						break;
					case 4: System.out.println("\nExiting Application...");
						break;
					default: System.out.println("\nInvalid input");
						break;
				} 
			}
		}
	}
