import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int [] arr = new int[1000];
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			arr[i] = input.nextInt();
			sum+=arr[i];
		}
		System.out.println(sum);
	}
}