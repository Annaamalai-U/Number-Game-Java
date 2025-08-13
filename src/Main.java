//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have N chances to guess the correct number.");
        System.out.println();
        System.out.println("Please select the difficulty level:");
        System.out.println("1. Easy (10 chances)");
        System.out.println("2. Medium (5 chances)");
        System.out.println("3. Hard (3 chances)");
        System.out.println();
        System.out.print("Enter your choice:");
        int choice = sc.nextInt();
        if(choice == 1) System.out.println("Great! You have selected the Easy difficulty level.");
        else if(choice == 2) System.out.println("Great! You have selected the Medium difficulty level.");
        else if(choice == 3) System.out.println("Great! You have selected the Hard difficulty level.");
        else System.out.println("Invalid Option");
    }
}