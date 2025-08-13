//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have N chances to guess the correct number.");
        System.out.println();
        int cont;
        int easyScore = 0;
        int mediumScore = 0;
        int hardScore = 0;
        int easyGames = 0;
        int mediumGames = 0;
        int hardGames =0;
       while(true){
           System.out.println("Please select the difficulty level:");
           System.out.println("1. Easy (10 chances)");
           System.out.println("2. Medium (5 chances)");
           System.out.println("3. Hard (3 chances)");
           System.out.println();
           System.out.print("Enter your choice:");
           int choice = sc.nextInt();
           if(choice==1 || choice==2 || choice==3){
               game G1 = new game(choice);
               if(choice == 1) easyGames++;
               else if(choice == 2) mediumGames++;
               else hardGames++;
               int Result = G1.startGame();
               if(Result != 0){
                   if(choice == 1)easyScore++;
                   else if(choice == 2) mediumScore++;
                   else hardScore++;
                   System.out.println("Congratulations! You guessed the correct number in "+ Result + " attempts");
               }
               else System.out.println("Oops! Better luck next time");
               System.out.println();
           }
           else{
               System.out.println("Invalid Option!!!");
               System.out.println("Kindly choose a valid option");
               System.out.println();
           }
           System.out.print("Enter 5 to continue:");
           cont = sc.nextInt();
           System.out.println();
           if(cont!=5){
               System.out.println("Game Summary");
               System.out.println("------------------------------------------");
               System.out.println("No.of. Easy Games Played: " + easyGames);
               System.out.println("Your Score in Easy Level is " + easyScore);
               if(easyScore!=0 && easyGames!=0) {
                   System.out.println("Game Winning percentage:" + ((double)easyScore / easyGames)*100+"%");
               }
               else{
                   if(easyGames == 0){
                       System.out.println("No Games are played in this Difficulty Level");
                   }
                   else{
                       System.out.println("Game Winning percentage:0%");
                   }
               }
               System.out.println("------------------------------------------");
               System.out.println("No.of. Medium Games Played: " + mediumGames);
               System.out.println("Your Score in Medium Level is " + mediumScore);
               if(mediumScore!=0 && mediumGames!=0) {
                   System.out.println("Game Winning percentage:" + ((double)mediumScore / mediumGames)*100+"%");
               }
               else{
                   if(mediumGames == 0){
                       System.out.println("No Games are played in this Difficulty Level");
                   }
                   else{
                       System.out.println("Game Winning percentage:0%");
                   }
               }
               System.out.println("------------------------------------------");
               System.out.println("No.of. Hard Games Played: " + hardGames);
               System.out.println("Your Score in Hard Level is " + hardScore);
               if(hardScore!=0 && hardGames!=0) {
                   System.out.println("Game Winning percentage:" + ((double)hardScore / hardGames)*100+"%");
               }
               else{
                   if(hardGames == 0){
                       System.out.println("No Games are played in this Difficulty Level");
                   }
                   else{
                       System.out.println("Game Winning percentage:0%");
                   }
               }
               System.out.println("------------------------------------------");
               System.out.println("Have a nice Day!!!");
               break;
           }
       }

    }
}