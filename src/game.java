import java.util.*;
public class game {
    public int choice;
    Scanner sc = new Scanner(System.in);
    public game(int choice){
        this.choice = choice;
        if(choice == 1) System.out.println("Great! You have selected the Easy difficulty level.");
        else if(choice == 2) System.out.println("Great! You have selected the Medium difficulty level.");
        else if(choice == 3) System.out.println("Great! You have selected the Hard difficulty level.");
        System.out.println();
    }
    public int randomGenerator(){
        Random rand = new Random();
        return rand.nextInt(100)+1;
    }

    public void hints(int answer,int guess){
        if(guess<answer){
            System.out.println("Incorrect! The number is greater than " + guess);
        }
        else if(guess>answer){
            System.out.println("Incorrect! The number is less than " + guess);
        }
    }
    public int startGame(){
        System.out.println("Let's start the game!");
        System.out.println("Hmmm!!!Yes I thought of a number");
        System.out.println("Give it a Try!!!");
        System.out.println();
        int answer = randomGenerator();
        System.out.println("Answer:"+answer);
        int guess;
        int cnt = 0;
        if(choice == 1){
            for(int i=0;i<10;i++){
                System.out.print("Enter Your Guess:");
                guess = sc.nextInt();
                hints(answer,guess);
                cnt++;
                if(guess == answer) return cnt;
                else continue;
            }
        }
        else if(choice == 2){
            for(int i=0;i<5;i++){
                System.out.print("Enter Your Guess:");
                guess = sc.nextInt();
                hints(answer,guess);
                cnt++;
                if(guess == answer) return cnt;
                else continue;
            }
        }
        else if(choice == 3){
            for(int i=0;i<3;i++){
                System.out.print("Enter Your Guess:");
                guess = sc.nextInt();
                hints(answer,guess);
                cnt++;
                if(guess == answer) return cnt;
                else continue;
            }
        }
        return 0;
    }
}
