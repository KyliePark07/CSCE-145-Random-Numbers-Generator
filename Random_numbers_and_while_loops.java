package random_numbers_and_while_loops;

import java.util.Random;
import java.util.Scanner;

public class Random_numbers_and_while_loops {
	public static void main(String[] args) {
		Scanner sin = new Scanner(System.in);
		Random rand = new Random();
		// Generate random number from 1 to 20 (inclusive)
		int randomNumber = rand.nextInt(20) + 1;
		// Generate random number from 0 to 19 (inclusive)
		int randomNumber2 = rand.nextInt(20);
		// Generate random boolean (true or false)
		boolean randomBoolean = rand.nextBoolean();
		System.out.println("What is the result of" + randomBoolean + "||" + randomBoolean + "?");

		System.out.println("Welcome to the Logic and Arithmetic Quiz!"
				+ "\n \"You'll get questions about logical operators (&&, ||, !) and arithmetic operators (+, -, *, /)\""
				+ "\n \"For logic questions, answer them 'true' or 'false'"
				+ "\n \"For arithmetic questions, enter integer answers" + "\n Let's begin!");
		int timesRun = 0;
		boolean continueLoop = true;
		while (continueLoop) {
			System.out.println("Do you want another question (yes/no)?");
			String response = sin.nextLine();
			if (!response.equals("yes")) {
				continueLoop = false;
			} else
				timesRun = timesRun + 1;
		}
		System.out.print(timesRun);

		int correctAnswers = 0;
		int incorrectAnswers = 0;
		boolean randomBoolean1 = rand.nextBoolean();
		boolean randomBoolean2 = rand.nextBoolean();
		boolean randomBoolean_equation1 = (randomBoolean1 || randomBoolean2);
		System.out.println("What is the result of " + randomBoolean1 + "||" + randomBoolean2 + "?");
		String user_answer = sin.nextLine();
		if (randomBoolean_equation1 == false) {
			if (user_answer == "false") {
				System.out.println("That's Correct!");
				correctAnswers++;
			} else {
				System.out.println("That's Incorrect...");
				incorrectAnswers++;
			}
			if (randomBoolean_equation1 == true) {
				if (user_answer == "true")
					;
				System.out.println("That's Correct!");
				correctAnswers++;
			} else {
				System.out.println("That's Incorrect...");
				incorrectAnswers++;
			}
			System.out.println("What is the result of " + randomBoolean1 + "||" + randomBoolean2 + "?");
			if (randomBoolean_equation1 == false) {
				if (user_answer == "false") {
					System.out.println("That's Correct!");
					correctAnswers++;
				} else {
					System.out.println("That's Incorrect...");
					incorrectAnswers++;
				}
			if (randomBoolean_equation1 == true) {
				if (user_answer == "true")
						;
					System.out.println("That's Correct!");
					correctAnswers++;
				} else {
					System.out.println("That's Incorrect...");
					incorrectAnswers++;
				}
			boolean randomBoolean_equation2 = (randomBoolean1 && randomBoolean2);
			System.out.println("What is the result of " + randomBoolean1 + "&&" + randomBoolean2 + "?");
			if (randomBoolean_equation1 == false) {
					if (user_answer == "false") {
						System.out.println("That's Correct!");
						correctAnswers++;
					} else {
						System.out.println("That's Incorrect...");
						incorrectAnswers++;
					}
			if (randomBoolean_equation1 == true) {
					if (user_answer == "true")
							;
						System.out.println("That's Correct!");
						correctAnswers++;
					} else {
						System.out.println("That's Incorrect...");
						incorrectAnswers++;
					}
			boolean randomBoolean_equation3 = (!randomBoolean);
			System.out.println("What is the result of !" + randomBoolean1+"?");
			if (randomBoolean_equation1 == false) {
					if (user_answer == "false") {
						System.out.println("That's Correct!");
						correctAnswers++;
					} else {
						System.out.println("That's Incorrect...");
						incorrectAnswers++;
					}
			if (randomBoolean_equation1 == true) {
					if (user_answer == "true")
							;
						System.out.println("That's Correct!");
						correctAnswers++;
					} else {
						System.out.println("That's Incorrect...");
						incorrectAnswers++;
					}
		}
	}
}}}}

