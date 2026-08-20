package pkg;

import java.util.Random;
import java.util.Scanner;

public class NumberGussingGame 
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		Random rand=new Random();
		
		int round=1;
		String playAgain;
		
		do
		{
			int secretNumber=rand.nextInt(100)+1;
			int maxAttempts=7;
			int attempts=0;
			boolean guessed=false;
			
			System.out.println("============Round " +round+ "============");
			System.out.println("Guess the number between 1 and 100");
			System.out.println("Maximum attempts: " +maxAttempts);
			
			while(attempts<maxAttempts)
			{
				System.out.println("Enter Your Guess: ");
				int guess=sc.nextInt();
				
				attempts++;
				
				System.out.println("Attempt: " + attempts + "/" +maxAttempts);
				
				if(guess>secretNumber)
				{
					System.out.println("Your Entered Number is High Compared To Secret number");
				}
				else if(guess<secretNumber)
				{
					System.out.println("Your Entered Number is Low Compared To Secret number");
				}
				else
				{
					System.out.println("Correct! You guessed the number.");
					guessed=true;
					break;
				}
			}
			
			if(!guessed)
			{
				System.out.println("You Lost...The Number Was: " +secretNumber);
			}
			
			System.out.println("Round" +round+ "summary: attempts used= " +attempts);
			
			System.out.println("Play Again? (Yes/No): ");
			playAgain=sc.next();
			
			round++;
		}while(playAgain.equalsIgnoreCase("yes"));
		
		System.out.println("Thanks For Playing!");
				
	}
	

}
