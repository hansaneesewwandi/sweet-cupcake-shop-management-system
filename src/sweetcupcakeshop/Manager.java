package sweetcupcakeshop;

import java.util.List;

public class Manager extends Cashier {

    public Manager(String username, String password) {
        super(username, password);
    }

    public void createUser(List<User> users, String username, String password) {
        users.add(new Cashier(username, password));
        System.out.println("New cashier account created successfully!");
    }

    @Override
    public boolean login(String username, String password) {
        return super.login(username, password);
    }
}

