//Students Name: Basel Najjar & Sami saed. Students ID: 1220073 & 1221643.

package Project1;

import java.util.Scanner;;

//Driver Class no.3:
public class Driver {
	Account A = new Account();
	double x=0;

	public static void main(String[] args) {
		Driver p=new Driver();
		Scanner input = new Scanner(System.in);
		
		Account A = new Account();
		Bank B = new Bank();
		boolean SB = true;
		
		while(SB) {
		displayMainMenu();
		int num = input.nextInt();
		
		switch(num){
		//1- Add Account.
		case 1: 
			B.addAccount();
			break;

			//2- View All Accounts.
		case 2:
			B.viewAccountDetails();
			break;

			//3- Add Amount.
		case 3:
			System.out.println();
			p.addAmount();
			break;

			//4- Withdraw Amount
		case 4: 
			p.withdrawAmount();
			break;

			//5- View Account Details.
		case 5:
			B.viewAccountDetails();
			break;

			//6- Modify Account.
		case 6:
			B.modifyAccountDetails();
			break;

			//7- Close an Account.
		case 7:
			B.closeAccount();
			break;

			//8- Exit.
		case 8:
			System.out.println("Exit.");
			SB = false;
			break;

			//You've entered an invalid number.
		default:
			System.out.println("You've entered an invalid number you should enter an number between(1-->8).");
		}
		}
	}


	

	// displays the main menu shown above 
	public static void displayMainMenu(){
		System.out.println("");
		System.out.println("Please select an operation (1-8):");
		System.out.println("1- Add Account.");
		System.out.println("2- View All Accounts.");
		System.out.println("3- Add Amount.");
		System.out.println("4- Withdraw Amount.");
		System.out.println("5- View Account Details.");
		System.out.println("6- Modify Account.");
		System.out.println("7- Close an Account.");
		System.out.println("8- Exit.");
	}	
		


	//increases the balance variable:
	public  void addAmount() {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the amount you want to add to your bank account.");
		int amount = input.nextInt();
		 x=A.getBalance();
		x+=amount;
		System.out.println("The new Balance: "+x);
	}
	

	
	//decreases the balance variable:
	public void withdrawAmount(){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the amount you want to withdraw from your bank account.");
		int amount = input.nextInt();
		x-=amount;
		System.out.println("The new Balance: "+x);
	}
	
}
