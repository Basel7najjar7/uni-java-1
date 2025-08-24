package javaproject;
import java.io.*;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) throws FileNotFoundException {
		//File f = new File("C:\\Users\\user\\Desktop\\File Handling\\test.txt");
//		FileWriter fw = new FileWriter("C:\\Users\\user\\Desktop\\File Handling\\test.txt");
//		PrintWriter pr = new PrintWriter(fw,true);
//		pr.println(97); 
//		pr.println("AAA"); 
//		pr.println('B'); 
//		pr.println(true);
		Scanner input = new Scanner(System.in);
		
		System.out.println(sum(5));
	} 
	public static int sum (int n) {
		if(n==0) {
			return 0;
		}
		return n + sum(n-1);
	}
}