package sweetcupcakeshop;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        CupcakeManager system = new CupcakeManager();

        System.out.println("=== Welcome to Sweet Cupcake Shop System ===");
        System.out.print("Enter Username: ");
        String username = input.nextLine();
        System.out.print("Enter Password: ");
        String password = input.nextLine();

        User loggedIn = system.authenticate(username, password);
        if (loggedIn == null) {
            System.out.println("Invalid login!");
            return;
        }

        System.out.println("Login Successful! Hello, " + loggedIn.getUsername());

        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. View Cupcake Details");
            System.out.println("2. Add Cupcake");
            System.out.println("3. Search Cupcake");
            if (loggedIn instanceof Manager) {
                System.out.println("4. Create Cashier Account");
            }
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1)
                ((Cashier) loggedIn).viewCupcakes(system.getCupcakes());
            else if (choice == 2) {
                System.out.print("Enter ID: ");
                String id = input.nextLine();
                System.out.print("Enter Name: ");
                String name = input.nextLine();
                System.out.print("Enter Category: ");
                String category = input.nextLine();
                System.out.print("Enter Price: ");
                double price = input.nextDouble();
                input.nextLine();

                Cupcake c = new Cupcake(id, name, category, price);
                ((Cashier) loggedIn).addCupcake(system.getCupcakes(), c);
                system.saveData();
            } else if (choice == 3) {
                System.out.print("Enter Category to Search: ");
                String category = input.nextLine();
                ((Cashier) loggedIn).searchCupcake(system.getCupcakes(), category);
            } else if (choice == 4 && loggedIn instanceof Manager) {
                System.out.print("Enter New Cashier Username: ");
                String uname = input.nextLine();
                System.out.print("Enter Password: ");
                String pass = input.nextLine();
                ((Manager) loggedIn).createUser(system.getUsers(), uname, pass);
            } else if (choice == 0) {
                exit = true;
                system.saveData();
                System.out.println("Thank you for using the system!");
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}

