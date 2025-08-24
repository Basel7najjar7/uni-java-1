//Students Name: Basel Najjar & Sami saed. Students ID: 1220073 & 1221643:

package Project1;
import java.util.Scanner;

//Account Class no.1:
public class Account {
	
	//Each account will have an:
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


	//getter for ID:
	public int getID() {
		return ID;
	}
	//setter for ID:
	public void setID(int iD) {
		ID = iD;
	}


	//getter for HolderName:	
	public String getHolderName() {
		return  HolderName;
	}
	//setter for HolderName:
	public void setHolderName(String  HolderName) {
		this.HolderName =  HolderName;
	}


	//getter for PhoneNumber:
	public long getPhoneNumber() {
		return this.PhoneNumber;
	}
	//setter for PhoneNumber:
	public void setPhoneNumber(long phoneNumber) {
		PhoneNumber = phoneNumber;
	}


	//getter for AccountType:
	public char getAccountType() {
		return this.AccountType;
	}
	//setter for AcoountType:
	public void setAccountType(char accountType) {
		AccountType = accountType;
	}


	//getter for Balance:
	public double getBalance() {
		return this.Balance;
	}
	//setter for Balance:
	public void setBalance(double Balance) {
		this.Balance = Balance;
	}
}
