import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
	//Hello my name is: Basel Najjar, Student ID:1220073;	
		
	Scanner input = new Scanner(System.in);
	
	System.out.println("1-Print primes between a and b.");
	System.out.println("2-Print special primes between a and b.");
	System.out.println("2-Print special primes between a and b.");
	System.out.println("3-Print special primes (reverse numbers) between a and b using recursion.");
	System.out.println("4-Exit.");
	System.out.println("Enter your choice: ");
	int value = input.nextInt();
	
	
	int a,b;	
	switch(value) {
	
	case 1:
		
		System.out.println("Enter a: ");
		 a = input.nextInt();
        System.out.println("Enter b: ");
		 b = input.nextInt();
		for(;a<b;a++) {
			if(isPrime(a)) {
			System.out.print("The prime is: " +a+".\t");
			}
		}
		break;
	case 2:	
		System.out.println("Enter a: ");
		 a = input.nextInt();
       System.out.println("Enter b: ");
		 b = input.nextInt();
		for(;a<b;a++) {
			if(isPrime(a)&&containsTwo(a)) {
				System.out.print("The number contains: "+a+".\t");
			}
		}
		break;
	case 3:	
		System.out.println("Enter a: ");
		 a = input.nextInt();
        System.out.println("Enter b: ");
		 b = input.nextInt();
		for(;a<b;a++) {
			if(isPrime(a)) {
				System.out.print("the num is: ");
				printReverse(a);
			}
		}
		break;
	default:
		System.out.println("Good Bye...");
		
	
	
	
	}
	

	}

	public static boolean isPrime(int x) {
		if(x<=1) {
			return false;
		}for(int i=2;i<=x/2;i++) {
			if(x%i==0) {
				return false;
			}
		}
		return true;
	
	}
	
	public static boolean containsTwo(int x) {
		for(;x>0;) {
			int dig = x%10;
			if(dig==2) {
				return true;
			}
		x/=10;
		}
	
		return false;
 
	}

	public static void printReverse(int x) {
		if(x<=9) {
			System.out.println(x);
			return;
		}System.out.print(x%10);
		printReverse(x/10);
	}













}
