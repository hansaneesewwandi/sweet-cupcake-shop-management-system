package sweetcupcakeshop;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainFrame extends JFrame {
    private CupcakeManager system;
    private User user;

    public MainFrame(CupcakeManager system, User user) {
        this.system = system;
        this.user = user;

        setTitle("Sweet Cupcake Shop - Main Menu");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(0, 1, 10, 10));

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JButton viewButton = new JButton("View Cupcakes");
        JButton addButton = new JButton("Add Cupcake");
        JButton searchButton = new JButton("Search Cupcake");
        JButton exitButton = new JButton("Exit");

        add(viewButton);
        add(addButton);
        add(searchButton);

        if (user instanceof Manager) {
            JButton createCashierButton = new JButton("Create Cashier Account");
            add(createCashierButton);

            // Example ActionListener
            createCashierButton.addActionListener(e -> {
                String uname = JOptionPane.showInputDialog(this, "Enter New Cashier Username:");
                String pass = JOptionPane.showInputDialog(this, "Enter Password:");
                ((Manager) user).createUser(system.getUsers(), uname, pass);
            });
        }

        add(exitButton);

        // ActionListeners
        viewButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "View Cupcakes clicked");
            // here you can open a JFrame/JDialog to show cupcakes in JTable
        });

        addButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Add Cupcake clicked");
            // here you can open a JFrame/JDialog to add cupcakes
        });

        searchButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Search Cupcake clicked");
            // here you can open a JFrame/JDialog to search cupcakes
        });

        exitButton.addActionListener(e -> {
            system.saveData();  // save cupcakes
            dispose();          // close main menu
        });
    }
}
