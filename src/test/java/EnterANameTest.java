import java.util.Scanner;

public class EnterANameTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a name");
        String string = scanner.nextLine();
        if (string.contains("John")) {
            System.out.println("Hello, John");
        } else {
            System.out.println("There is no such name");
        }
    }
}
