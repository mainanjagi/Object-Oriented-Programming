import java.util.Scanner;

public class SWITCH {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select EB Connection Type: ");
        System.out.println("1. Domestic");
        System.out.println("2. Commercial");
        System.out.println("Enter your choice(1 or 2): ");
        int choice = scanner.nextInt();

        System.out.println("Enter units consumed: ");
        int units = scanner.nextInt();

        double amount = 0;
        final double DRATE_A=15, CRATE_A=30;
        switch (choice) {
            case 1:
                if (units <= 100) {
                    amount = units * DRATE_A;
                } else {
                    System.out.println("This system only covers first 100 units.");
                }
                break;

            case 2:
                if (units <= 100) {
                    amount = units * CRATE_A;
                }else {
                    System.out.println("This system only covers first 100 units.");
                }
                break;

            default:
                System.out.println("Invalid choice. Please enter 1 or 2.");
                return;
        }
        System.out.println("Bill Amount: Ksh "+amount);
    }
}
