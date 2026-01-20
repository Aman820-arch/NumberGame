import java.util.*;
class GuessNumber 
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        int num = 45;
        int maxAttempts = 5;
        System.out.println("Guess the number (1-100). You have 4 tries!");
        for (int i = 1; i <= maxAttempts; i++) 
        {
             System.out.print("Attempt " + i + ": ");
             int guess = sc.nextInt();
             if (guess == num) 
             {
                 System.out.println("Correct! You won.");
                 break;
             }
             else if (guess > num) 
             {
                 System.out.println("Your guess is too high!");
             } 
             else 
             {
                 System.out.println("Your guess is too low!");
             }
             if (i == maxAttempts) 
             {
                 System.out.println("Out of tries! The number was " + num);
             }
        }
    }
}
