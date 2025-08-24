//Students Name: Basel Najjar & Sami saed. Students ID: 1220073 & 1221643:

package project;

//Account Class no.1:
public class Account {

	private int ID;
	private String  HolderName;
	private long PhoneNumber;
	private char AccountType;
	private double Balance;

	// adds information for a new account
	public void addAccount(int ID, String  HolderName, long PhoneNumber, char AccountType, double Balance){
		this.ID = ID;
		this. HolderName =  HolderName;
		this.PhoneNumber = PhoneNumber;
		this.AccountType = AccountType;
		this.Balance = Balance;
	}



	public int getID() {
		return ID;
	}



	public void setID(int iD) {
		ID = iD;
	}



	public String getHolderName() {
		return  HolderName;
	}



	public void setHolderName(String  HolderName) {
		this.HolderName =  HolderName;
	}



	public long getPhoneNumber() {
		return this.PhoneNumber;
	}



	public void setPhoneNumber(long phoneNumber) {
		PhoneNumber = phoneNumber;
	}



	public char getAccountType() {
		return this.AccountType;
	}



	public void setAccountType(char accountType) {
		AccountType = accountType;
	}



	public double getBalance() {
		return this.Balance;
	}



	public void setBalance(double Balance) {
		this.Balance = Balance;
	}

	public String toString() {
		return "Account [ID=" + ID + ", HolderName=" + HolderName + ", PhoneNumber=" + PhoneNumber + ", AccountType="
				+ AccountType + ", Balance=" + Balance + "]";
	}


}