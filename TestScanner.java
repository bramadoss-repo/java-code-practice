import java.util.Scanner;

public class TestScanner {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter an integer:");
        String s = scan.next();
        System.out.println(s);
    }
}
