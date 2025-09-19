import org.checkerframework.checker.units.qual.A;

import java.util.Scanner;

public class scanner {
    public static void main(String[] args) {
        String Name;
        int age;
        String age_command;
        String hobby;
         String wish;
         String byecommand;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Hai");
        System.out.println("What is your name");
        Name = scanner.nextLine();
        System.out.println("Hai" + Name );
        System.out.println("Whats your age");
        age = scanner.nextInt();
        System.out.println("oh you are "+age+" years old that's good");
        age_command = scanner.nextLine();
        System.out.println("whats your hobby");
        hobby = scanner.nextLine();
        System.out.println("oh Nice hobby even I like "+hobby);
        System.out.println("What you want to become in future");
        wish = scanner.nextLine();
        System.out.println("I wish you to become "+wish);
        System.out.println("Thank you "+Name+" for sharing your information");
        System.out.println("Bye "+Name);
        System.out.println("Good to share your details");
        System.out.println("Take care "+Name);
        byecommand =scanner.nextLine();


    }
}