import java.util.Random;
import java.util.Scanner;

public class ArrayTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Enter the length of the array");
        int l = scanner.nextInt();
        System.out.println();
        Integer mass[] = new Integer[l];
        for (int i = 0; i < l; i++) {
            mass[i] = random.nextInt(9);
        }
        System.out.println("The resulting array:");
        for (int i = 0; i < l; i++) {
            System.out.print(mass[i] + " ");
        }
        System.out.println();
        System.out.println();
        System.out.println("Array elements are multiples of 3:");
        for (int i = 0; i < l; i++) {
            if (mass[i] % 3 == 0) {
                System.out.print(mass[i] + " ");
            }
        }
    }
}
