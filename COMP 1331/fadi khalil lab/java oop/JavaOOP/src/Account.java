
public class Account {
	private int accountNo;
	private String name;
	private float amount;
	
	public void insert(int a, String n, float amt) {
		this.accountNo = a;
		this.name = n;
		this.amount=amt;
	}
	
	public void deposit(float amt) {
		this.amount = this.amount + amt;
		System.out.println(amt + "depoited");
	}
	
	public void widthdraw(float amt) {
		if(this.amount<amt) {
			System.out.println("Instuclrution Balance");
		}else {
			this.amount = this.amount - amt;
			System.out.println("width drawn");
		}
	}
	
	public void checkBalance() {
		System.out.println("The Balance " + this.amount);
	}

	public String toString() {
		return "Account [accountNo=" + accountNo + ", name=" + name + ", amount=" + amount + "]";
	}
	
}
