import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		
		
		System.out.println("num:");
		int num = input.nextInt();
		System.out.println("the rev"+revers(num));
	}

	
	public static int revers(int n) {
	    int rev = 0;
	    
	    while (n != 0) {
	        int digit = n % 10;
	        rev= rev * 10 + digit;
	        n /= 10;
	    }
	    
	    return rev;
	}
}
