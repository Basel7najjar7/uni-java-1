//Students Name: Basel Najjar & Sami saed. Students ID: 1220073 & 1221643.

package Project1;

//Bank Class no.2:
public class Bank {
	
	//An object:
	Account a = new Account();
	
	//displays all the Accounts details:
	public void displayAccounts(){
		System.out.println("The account id: "+a.getID());
		System.out.println("The holder name: "+a.getHolderName());
	}
	
	
	// adds information for a new account:
	public void addAccount() {
		System.out.println("A new Account information added to the file.");
	}
	
	
	// removes information of old account
	public void closeAccount() {
		System.out.println("Account information remove from the file.");
	}
	
	
	// searches for a certain account details
	public void viewAccountDetails() {
		System.out.println("The account id: "+a.getID());
		System.out.println("The holder name: "+a.getHolderName());
		System.out.println("The phone number is: "+a.getPhoneNumber());
		System.out.println("The Account type: "+a.getAccountType());
		System.out.println("The Balance: "+a.getBalance());
	}
	
	
	//modifies a certain account details
	public void modifyAccountDetails() {
		System.out.println("Your modify has been added to your account information.");
	}
	
	
	// uploads account data from file
	public void uploadDataFile() {
		System.out.println("Your Acoount data have been uploded from the file.");
	}
	
	// saves account data updates to file
	public void updateDataFile() {
		System.out.println("Your Account data have been updated to the file.");
	}
}
