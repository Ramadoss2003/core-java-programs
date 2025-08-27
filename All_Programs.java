package Conditional_Operator;

import java.util.*;

public class All_Programs {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) throws Exception {
		System.out.println("Check the number is Even or Odd");
		checkEven();
		System.out.println("Find largest of two numbers");
		largestTwo();
		System.out.println("Check eligible for vote");
		voteCheck();
		System.out.println("Check the number is positive nor negative");
		posNegZero();
		System.out.println("Find Smallest of three numbers");
		smallestThree();
		System.out.println("Find the greatest of three numbers");
		greatestThree();
		System.out.println("Check the letter is vowel or consonant");
		vowConst();
		System.out.println("Find the grade based on Marks");
		gradMarks();
		System.out.println("Find the absolute value");
		absolute();

	}

	public static void checkEven() throws Exception{
		System.out.print("Enter your number :");
		int num = sc.nextInt();

		String res = (num % 2 == 0) ? "Even" : "Odd";
		System.out.println(res);
		Thread.sleep(2000);
	}

	public static void largestTwo() throws Exception{
		System.out.print("Enter your a :");
		int a = sc.nextInt();
		System.out.print("Enter your b :");
		int b = sc.nextInt();

		String res = (a > b) ? "A is greater" : "B is greater";
		System.out.println(res);
		Thread.sleep(2000);

	}

	public static void voteCheck() throws Exception{
		System.out.print("Enter your age:");
		int age = sc.nextInt();

		String res = (age >= 18) ? "Eligible for vote" : "Not eligible for vote";
		System.out.println(res);
		Thread.sleep(2000);
	}

	public static void posNegZero() throws Exception{
		System.out.print("Enter your number :");
		int num = sc.nextInt();

		String res = (num == 0 ? "Zero" : num > 0 ? "positive" : "negative");
		System.out.println(res);
		Thread.sleep(2000);
	}

	public static void smallestThree() throws Exception{
		System.out.print("Enter your a value :");
		int a = sc.nextInt();
		System.out.print("Enter your b value :");
		int b = sc.nextInt();
		System.out.print("Enter your c value :");
		int c = sc.nextInt();
		int res = (a < b) ? (a < c ? a : c) : (b < c ? b : c);
		System.out.println("Smallest number is :" + res);
		Thread.sleep(2000);
	}

	public static void greatestThree() throws Exception{
		System.out.print("Enter your a value :");
		int a = sc.nextInt();
		System.out.print("Enter your b value :");
		int b = sc.nextInt();
		System.out.print("Enter your c value :");
		int c = sc.nextInt();
		int res = (a > b) ? (a > c ? a : c) : (b > c ? b : c);
		System.out.println("Largest number is :" + res);
		Thread.sleep(2000);
	}

	public static void vowConst() throws Exception{
		System.out.print("Enter letter :");
		char ch = sc.next().charAt(0);

		if (!Character.isLetter(ch)) {
			System.out.println("invalid input please enter valid input");
			return;
		}

		String res = (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' || ch == 'a' || ch == 'e'
				|| ch == 'i' || ch == 'o' || ch == 'u' ? "vowel" : "consonent");
		System.out.println("The letter is :" + res);
		Thread.sleep(2000);
	}

	public static void gradMarks() throws Exception{
		System.out.print("Enter your marks :");
		int mark = sc.nextInt();

		if (mark < 0 || mark > 100) {
			System.out.println("Ivalid mark please enter valid mark");
			return;
		}

		String res = (mark >= 90 ? "A grade"
				: mark >= 80 ? "B grade"
						: mark >= 70 ? "C grade" : mark >= 60 ? "D grade" : mark >= 50 ? "E Grade" : "Fail");
		if (mark <= 49) {
			System.err.println("Fail");
			return;
		}
		System.out.println("Based on your mark :" + res);
		Thread.sleep(2000);
	}

	public static void absolute() {
		System.out.println("Enter your number :");
		int num = sc.nextInt();

		int abs = (num >= 0) ? num : -num;
		System.out.println(num + " absolute value is :" + abs);
	}
}
