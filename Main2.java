import java.util.Scanner;

public class Main2 {

    public static Candidate getCandidateDetails() throws InvalidInternException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the candidate details:");

        System.out.println("Name:");
        String name = scanner.next();


        System.out.println("Enter Percentage in 10th:");
        int percentage = scanner.nextInt();

        if (percentage < 50) {
            throw new InvalidInternException("Registration Failed. Percentage is below 50%");
        } else {
            Candidate candidate = new Candidate();
            candidate.setName(name);
            candidate.setPercentage(percentage);
            return candidate;
        }
    }

    public static void main(String[] args) {
         System.out.println("Welcome to Interthiring Tool");

        try {
            Candidate candidate = getCandidateDetails();
            System.out.println("Registration Successful");
        } catch (InvalidInternException e) {
            System.out.println(e.getMessage());
        }
    }
}
