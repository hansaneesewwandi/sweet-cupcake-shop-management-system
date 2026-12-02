package sweetcupcakeshop;

import java.util.List;

public class Cashier extends User {

    public Cashier(String username, String password) {
        super(username, password);
    }

    @Override
    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public void viewCupcakes(List<Cupcake> cupcakes) {
        System.out.println("\n--- Cupcake List ---");
        for (Cupcake c : cupcakes) {
            System.out.println(c);
        }
    }

    public void addCupcake(List<Cupcake> cupcakes, Cupcake newCupcake) {
        cupcakes.add(newCupcake);
        System.out.println("Cupcake added successfully!");
    }

    public void searchCupcake(List<Cupcake> cupcakes, String category) {
        System.out.println("\n--- Search Results for Category: " + category + " ---");
        for (Cupcake c : cupcakes) {
            if (c.getCategory().equalsIgnoreCase(category)) {
                System.out.println(c);
            }
        }
    }
}
