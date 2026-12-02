package sweetcupcakeshop;

import java.util.List;
import javax.swing.JOptionPane;

public class MainMenu extends javax.swing.JFrame {
    

    private final CupcakeManager system;
    private final User loggedIn;  
    
    public MainMenu(User user, CupcakeManager manager) {
        initComponents(); 
        this.loggedIn = user;
        this.system = manager;
        
        if (!(loggedIn instanceof Manager)) {
        btnCreateCashier.setEnabled(false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblmenu = new javax.swing.JLabel();
        btnViewCupcakes = new javax.swing.JButton();
        btnAddCupcake = new javax.swing.JButton();
        btnSearchCupcake = new javax.swing.JButton();
        btnCreateCashier = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblmenu.setBackground(new java.awt.Color(153, 255, 255));
        lblmenu.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        lblmenu.setForeground(new java.awt.Color(0, 0, 204));
        lblmenu.setText("---Sweet Cupcake Shop Main Menu---");

        btnViewCupcakes.setBackground(new java.awt.Color(204, 204, 255));
        btnViewCupcakes.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnViewCupcakes.setForeground(new java.awt.Color(0, 0, 255));
        btnViewCupcakes.setText("View Cupcake Details ");
        btnViewCupcakes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewCupcakesActionPerformed(evt);
            }
        });

        btnAddCupcake.setBackground(new java.awt.Color(204, 204, 255));
        btnAddCupcake.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnAddCupcake.setForeground(new java.awt.Color(0, 0, 255));
        btnAddCupcake.setText("Add Cupcake");
        btnAddCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddCupcakeActionPerformed(evt);
            }
        });

        btnSearchCupcake.setBackground(new java.awt.Color(204, 204, 255));
        btnSearchCupcake.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnSearchCupcake.setForeground(new java.awt.Color(0, 0, 255));
        btnSearchCupcake.setText("Search Cupcake");
        btnSearchCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchCupcakeActionPerformed(evt);
            }
        });

        btnCreateCashier.setBackground(new java.awt.Color(204, 204, 255));
        btnCreateCashier.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnCreateCashier.setForeground(new java.awt.Color(0, 0, 255));
        btnCreateCashier.setText("Create Cashier Account");
        btnCreateCashier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateCashierActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(204, 204, 255));
        jButton5.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(0, 0, 255));
        jButton5.setText("Exit");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(lblmenu)
                .addContainerGap(43, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnCreateCashier, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)
                    .addComponent(btnViewCupcakes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAddCupcake, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSearchCupcake, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblmenu)
                .addGap(30, 30, 30)
                .addComponent(btnViewCupcakes, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnAddCupcake, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSearchCupcake, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(btnCreateCashier, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddCupcakeActionPerformed
  try {
   
        String id = JOptionPane.showInputDialog(this, "Enter ID:");
        String name = JOptionPane.showInputDialog(this, "Enter Name:");
        String category = JOptionPane.showInputDialog(this, "Enter Category:");
        double price = Double.parseDouble(JOptionPane.showInputDialog(this, "Enter Price:"));

        Cupcake c = new Cupcake(id, name, category, price);

        if (loggedIn instanceof Cashier) {
            ((Cashier) loggedIn).addCupcake(this.system.getCupcakes(), c);
            this.system.saveData();
            JOptionPane.showMessageDialog(this, "Cupcake Added Successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Only cashiers can add cupcakes!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Invalid price entered!", "Error", JOptionPane.ERROR_MESSAGE);
    }
        
    }//GEN-LAST:event_btnAddCupcakeActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
    this.system.saveData();
    System.exit(0);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void btnViewCupcakesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewCupcakesActionPerformed
    List<Cupcake> cupcakes = this.system.getCupcakes();
    StringBuilder sb = new StringBuilder();
    for (Cupcake c : cupcakes) {
        sb.append(c).append("\n");
    }
    JOptionPane.showMessageDialog(this, sb.toString(), "Cupcake List", JOptionPane.INFORMATION_MESSAGE);
    
    }//GEN-LAST:event_btnViewCupcakesActionPerformed

    private void btnSearchCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchCupcakeActionPerformed
    String category = JOptionPane.showInputDialog(this, "Enter Category to Search:");
    List<Cupcake> cupcakes = this.system.getCupcakes();
    StringBuilder sb = new StringBuilder();
    for (Cupcake c : cupcakes) {
        if (c.getCategory().equalsIgnoreCase(category)) {
            sb.append(c).append("\n");
        }
    }
    JOptionPane.showMessageDialog(this, sb.length() == 0 ? "No cupcakes found." : sb.toString(),
            "Search Results", JOptionPane.INFORMATION_MESSAGE);
     
    }//GEN-LAST:event_btnSearchCupcakeActionPerformed

    private void btnCreateCashierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateCashierActionPerformed
    if (loggedIn instanceof Manager manager) {
        String uname = JOptionPane.showInputDialog(this, "Enter New Cashier Username:");
        String pass = JOptionPane.showInputDialog(this, "Enter Password:");
            manager.createUser(this.system.getUsers(), uname, pass);
        JOptionPane.showMessageDialog(this, "New Cashier Account Created!");
    }
    }//GEN-LAST:event_btnCreateCashierActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> {
        new LoginFrame().setVisible(true);
    });
        new LoginFrame().setVisible(true);

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddCupcake;
    private javax.swing.JButton btnCreateCashier;
    private javax.swing.JButton btnSearchCupcake;
    private javax.swing.JButton btnViewCupcakes;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel lblmenu;
    // End of variables declaration//GEN-END:variables
}
