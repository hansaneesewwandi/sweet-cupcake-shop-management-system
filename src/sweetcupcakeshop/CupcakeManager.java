package sweetcupcakeshop;

import java.util.*;

public class CupcakeManager {
    private List<Cupcake> cupcakes;
    private List<User> users;

    public CupcakeManager() {
        cupcakes = FileHandler.loadCupcakes("data/cupcakes.txt");
        users = new ArrayList<>();
        users.add(new Manager("admin", "1234")); // default manager
        users.add(new Cashier("cashier", "1234")); // default cashier
    }

    public User authenticate(String username, String password) {
        for (User user : users) {
            if (user.login(username, password)) {
                return user;
            }
        }
        return null;
    }

    public List<Cupcake> getCupcakes() { return cupcakes; }
    public List<User> getUsers() { return users; }

    public void saveData() {
        FileHandler.saveCupcakes("data/cupcakes.txt", cupcakes);
    }
}

