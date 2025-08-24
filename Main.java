import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        byte choice;
        int guess, num;
        int score = 100;
        boolean hasGuessed = false;
        boolean exit = false;
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("===Welcome to Number Guessing Game===");
        while(true) {
            System.out.println("\n\nSelect choice-->");
            System.out.println("1.Play Game\n2.Exit");
            System.out.print("Enter choice  = ");
            choice = scanner.nextByte();
            switch(choice){
                case 1:
                    System.out.println("Guess the number between 1 and 100 in 10 chances");
                    num = random.nextInt(1,101);
                    for(int i=1; i<=10; i++){
                        System.out.printf("Chance %d = ",i);
                        guess = scanner.nextInt();
                        if(guess == num){
                            System.out.println("Congratulation! You guessed right");
                            hasGuessed = true;
                            break;
                        }
                        else{
                            score = score - 10;
                        }
                        if(guess > num){
                            System.out.println("your guess is larger than the number!");
                        }
                        else{
                            System.out.println("your guess is smaller than the number!");
                        }
                    }
                    if(hasGuessed == true){
                        System.out.printf("Your final score is: %d", score);
                        break;
                    }
                case 2:
                    System.out.println("===Program terminated succesfully===");
                    exit = true;
                    break;
            }
            if(exit == true){
                break;
            }
        }
    }
}
