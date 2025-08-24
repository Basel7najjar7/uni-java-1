//Students Name: Basel Najjar & Sami saed. Students ID: 1220073 & 1221643.

package project;

import java.io.FileNotFoundException;
import java.util.Scanner;;

//Driver Class no.3:
public class Driver {

	//Object from Account class:
	Account A = new Account();
	//A scanner:
	Scanner input = new Scanner(System.in);

	public static void main(String[] args) throws FileNotFoundException {
		//A scanner:
		Scanner input = new Scanner(System.in);
		//Object from Account class:
		Account A = new Account();
		//boolean:
		boolean SB = true;
		//onject from Bank class
		Bank B = new Bank();
		Driver p = new Driver();
		while(SB) {
			displayMainMenu();
			int num = input.nextInt();

			switch(num){
			//1- Add Account.
			case 1: 
				p.inputs();
				B.addAccount(A);
				break;

				//2- View All Accounts.
			case 2:
				B.displayAccounts();
				break;

				//3- Add Amount.
			case 3:
				System.out.println();
				p.addAmount(num);
				break;

				//4- Withdraw Amount
			case 4: 
				p.withdrawAmount();
				break;

				//5- View Account Details.
			case 5:
				B.viewAccountDetails(num);
				break;

				//6- Modify Account.
			case 6:
				B.modifyAccountDetails(A);
				break;

				//7- Close an Account.
			case 7:
				B.closeAccount(A);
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
	public void addAmount(int num) {

		Bank B = new Bank();
		System.out.print("Enter your ID: ");
		int id = input.nextInt();
		Account found = B.AccountById(id);
		if (found!= null) {
			System.out.print("Enter the amount you want to add: ");
			double amount = input.nextDouble();
			found.setBalance(found.getBalance() + amount);
			System.out.println("Amount added successfully.\nNew balance: " + found.getBalance());
		} else {
			System.out.println("ERROR: Account not found.");
		}
	}



	//decreases the balance variable:
	public void withdrawAmount(){

		Bank B = new Bank();

		System.out.print("Enter yourID: ");
		int id = input.nextInt();
		Account found = B.AccountById(id);
		if (found != null) {
			System.out.print("Enter the amount you want to take: ");
			double amount = input.nextDouble();
			if (found.getAccountType() == 's' && amount > 500) {
				System.out.println("Withdrawal is not possible, your account type is save , the account holder cannot withdraw more than 500.");
			} else if (found.getBalance() >= amount) {
				found.setBalance(found.getBalance() - amount);
				System.out.println("Amount withdrawn successfully.\nNew balance: " + found.getBalance());
			} else {
				System.out.println("you dont have enough money.");
			}
		} else {
			System.out.println("ERROR: Account not found.");
		}

	}

	public void inputs() {


		Scanner input = new Scanner(System.in);
		Bank B = new Bank();
		try{
		
			System.out.print("Enter ID: ");
			int id = input.nextInt();
			System.out.print("Enter name: ");
			String Name = input.next();
			System.out.print("Enter phone number: ");
			long phoneNumber = input.nextLong();
			System.out.print("Enter account type (s: saving, o: others): ");
			char accountType = input.next().charAt(0);
			System.out.print("Enter balance: ");
			double balance = input.nextDouble();
			
		}catch(Exception e) {
			System.out.println(e);
		}
	}
}