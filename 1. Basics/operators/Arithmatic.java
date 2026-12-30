package operators;

public class Arithmatic {
    public static void main(String[] args) {
        int CurrentStreak=45;
        int CurrentGoal=78;

        int Sum= CurrentStreak+CurrentGoal;
        int difference=CurrentStreak-CurrentGoal;
        int multiply=CurrentStreak*CurrentGoal;
        int division=CurrentStreak/CurrentGoal;
        int modulus=CurrentStreak%CurrentGoal;

        System.out.println("the sum is"+Sum);
        System.out.println("the difference is"+difference);
        System.out.println("the multiplication is"+multiply);
        System.out.println("the division is"+division);
        System.out.println("the modulus is"+modulus);

    }  
    
}
