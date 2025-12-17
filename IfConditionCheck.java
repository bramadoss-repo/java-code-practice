import java.util.Scanner;

public class IfConditionCheck {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");

        // String input
        String name = sc.nextLine();

        System.out.println("Enter your gender (M/F): ");

        // Character input
        char gender = sc.next().charAt(0);

        // Numerical data input
        // byte, short and float can be read

        System.out.println("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("Enter your cgpa: ");
        double cgpa = sc.nextDouble();

        // Print the values to check if the input was
        // correctly obtained.
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Age: " + age);

        System.out.println("CGPA: " + cgpa);
        sc.close();
    }

}
