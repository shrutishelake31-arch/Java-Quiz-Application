import java.util.Scanner;

public class Quiz{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("===== JAVA QUIZ APPLICATION =====\n");

        // Question 1
        System.out.println("Q1. Which keyword is used to create an object in Java?");
        System.out.println("A. class");
        System.out.println("B. new");
        System.out.println("C. object");
        System.out.println("D. create");
        System.out.print("Answer: ");
        char ans = Character.toUpperCase(sc.next().charAt(0));

        if (ans == 'B') {
            score++;
        }

        // Question 2
        System.out.println("\nQ2. Which method is the entry point of a Java program?");
        System.out.println("A. start()");
        System.out.println("B. run()");
        System.out.println("C. main()");
        System.out.println("D. execute()");
        System.out.print("Answer: ");
        ans = Character.toUpperCase(sc.next().charAt(0));

        if (ans == 'C') {
            score++;
        }

        // Question 3
        System.out.println("\nQ3. Which loop executes at least once?");
        System.out.println("A. for");
        System.out.println("B. while");
        System.out.println("C. do-while");
        System.out.println("D. foreach");
        System.out.print("Answer: ");
        ans = Character.toUpperCase(sc.next().charAt(0));

        if (ans == 'C') {
            score++;
        }

        // Question 4
        System.out.println("\nQ4. Which data type stores decimal values?");
        System.out.println("A. int");
        System.out.println("B. char");
        System.out.println("C. double");
        System.out.println("D. boolean");
        System.out.print("Answer: ");
        ans = Character.toUpperCase(sc.next().charAt(0));

        if (ans == 'C') {
            score++;
        }

        // Question 5
        System.out.println("\nQ5. Which operator is used for comparison?");
        System.out.println("A. =");
        System.out.println("B. ==");
        System.out.println("C. +");b
        System.out.println("D. &&");
        System.out.print("Answer: ");
        ans = Character.toUpperCase(sc.next().charAt(0));

        if (ans == 'B') {
            score++;
        }

        // Result
        System.out.println("\n===== RESULT =====");
        System.out.println("Your Score: " + score + "/5");

        if (score == 5) {
            System.out.println("Excellent! 🎉");
        } else if (score >= 3) {
            System.out.println("Good Job! 👍");
        } else {
            System.out.println("Keep Practicing! 📚");
        }

        sc.close();
    }
}