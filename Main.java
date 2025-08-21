package ExceptionHandling16July.vote;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter your age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter your nationality: ");
            String nationality = sc.nextLine();


            if (age < 18) {
                throw new UnderageVoterException("You are under 18. Not eligible to vote.");
            }


            if (!nationality.equalsIgnoreCase("Indian")) {
                throw new IneligibleNationalityException("Indian citizens are allowed to vote.");
            }


            System.out.println("You are eligible to vote.");

        } catch (UnderageVoterException | IneligibleNationalityException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            System.out.println("Thank you for using the voting eligibility checker.");
        }

        sc.close();

    }
}
