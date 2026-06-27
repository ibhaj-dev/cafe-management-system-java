import java.util.Scanner;

public class cafe {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        double totalBill = 0;

        do {
            System.out.println("\n===== CAFE MENU =====");
            System.out.println("1. Coffee - Rs 50");
            System.out.println("2. Tea - Rs 30");
            System.out.println("3. Sandwich - Rs 80");
            System.out.println("4. Burger - Rs 120");
            System.out.println("5. Exit & Generate Bill");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    totalBill += 50;
                    System.out.println("Coffee Added!");
                    break;

                case 2:
                    totalBill += 30;
                    System.out.println("Tea Added!");
                    break;

                case 3:
                    totalBill += 80;
                    System.out.println("Sandwich Added!");
                    break;

                case 4:
                    totalBill += 120;
                    System.out.println("Burger Added!");
                    break;

                case 5:
                    System.out.println("\nGenerating Bill...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        double discount = 0;

if (totalBill > 500) {
    discount = totalBill * 0.10;
}

double finalBill = totalBill - discount;

System.out.println("\n===== BILL =====");
System.out.println("Total Bill = Rs " + totalBill);
System.out.println("Discount = Rs " + discount);
System.out.println("Final Bill = Rs " + finalBill);

        sc.close();
    }
}