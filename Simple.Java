import java.util.Scanner;

public class ShoppingCart {

    static Scanner sc = new Scanner(System.in);

    static String[] products = new String[20];
    static double[] prices = new double[20];
    static int[] quantities = new int[20];
    static int count = 0;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== SHOPPING CART =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Cart");
            System.out.println("3. Calculate Bill");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewCart();
                    break;

                case 3:
                    calculateBill();
                    break;

                case 4:
                    System.out.println("Thank You for Shopping!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }

    static void addProduct() {

        System.out.print("Enter Product Name: ");
        products[count] = sc.nextLine();

        System.out.print("Enter Price: ");
        prices[count] = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        quantities[count] = sc.nextInt();

        count++;

        System.out.println("Product Added Successfully!");
    }

    static void viewCart() {

        if (count == 0) {
            System.out.println("Cart is Empty.");
            return;
        }

        System.out.println("\n===== CART ITEMS =====");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + products[i]);
            System.out.println("Price    : ₹" + prices[i]);
            System.out.println("Quantity : " + quantities[i]);
            System.out.println("-------------------------");
        }
    }

    static void calculateBill() {

        double total = 0;

        for (int i = 0; i < count; i++) {
            total += prices[i] * quantities[i];
        }

        System.out.println("\n===== BILL =====");
        System.out.println("Total Amount: ₹" + total);

        if (total >= 2000) {
            System.out.println("Discount: 10%");
            System.out.println("Final Amount: ₹" + (total * 0.90));
        } else {
            System.out.println("No Discount");
        }
    }
}

import java.util.Scanner;

public class RailwayBooking {

    static String[] passengers = new String[5];
    static int count = 0;
    static int availableSeats = 5;

    static void bookTicket(String name) {
        if (availableSeats > 0) {
            passengers[count] = name;
            count++;
            availableSeats--;

            System.out.println("Ticket booked successfully!");
        } else {
            System.out.println("No seats available!");
        }
    }

    static void viewBookings() {
        if (count == 0) {
            System.out.println("No bookings found!");
            return;
        }

        System.out.println("\n===== PASSENGER LIST =====");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + passengers[i]);
        }
    }

    static void cancelTicket(String name) {
        for (int i = 0; i < count; i++) {

            if (passengers[i].equalsIgnoreCase(name)) {

                for (int j = i; j < count - 1; j++) {
                    passengers[j] = passengers[j + 1];
                }

                count--;
                availableSeats++;

                System.out.println("Ticket cancelled!");
                return;
            }
        }

        System.out.println("Passenger not found!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== RAILWAY BOOKING =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Bookings");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Available Seats");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Passenger name: ");
                    String name = sc.nextLine();
                    bookTicket(name);
                    break;

                case 2:
                    viewBookings();
                    break;

                case 3:
                    System.out.print("Enter passenger name: ");
                    String cancelName = sc.nextLine();
                    cancelTicket(cancelName);
                    break;

                case 4:
                    System.out.println("Available seats: " + availableSeats);
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}


import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"Rock", "Paper", "Scissors"};

        System.out.println("=== Rock Paper Scissors ===");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        System.out.print("Enter your choice: ");
        int user = sc.nextInt();

        if (user < 1 || user > 3) {
            System.out.println("Invalid choice!");
        } else {
            int computer = random.nextInt(3) + 1;

            System.out.println("You: " + choices[user - 1]);
            System.out.println("Computer: " + choices[computer - 1]);

            if (user == computer) {
                System.out.println("It's a Draw!");
            } else if (
                (user == 1 && computer == 3) ||
                (user == 2 && computer == 1) ||
                (user == 3 && computer == 2)
            ) {
                System.out.println("You Win!");
            } else {
                System.out.println("Computer Wins!");
            }
        }

        sc.close();
    }
}


import java.util.Scanner;
import java.util.Random;

public class PasswordGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String characters =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ" +
            "abcdefghijklmnopqrstuvwxyz" +
            "0123456789@#$%&*!";

        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        if (length < 8) {
            System.out.println("Password must be at least 8 characters!");
        } else {

            StringBuilder password = new StringBuilder();

            for (int i = 0; i < length; i++) {

                int index = random.nextInt(characters.length());

                password.append(characters.charAt(index));
            }

            System.out.println("\nGenerated Password:");
            System.out.println(password);
        }

        sc.close();
    }
}
