import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

class LoginFrame extends JFrame implements ActionListener {

    private Container c;
    private JTextField tname;
    private JPasswordField tmno;
    private JButton sub, newUserBtn, forgotPassBtn;
    private String username;

    public LoginFrame() {

        setTitle("Login Form");
        setBounds(300, 90, 900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        c = getContentPane();
        c.setLayout(null);

        JLabel title = new JLabel("Login Form");
        title.setFont(new Font("Arial", Font.PLAIN, 30));
        title.setBounds(300, 30, 300, 30);
        c.add(title);

        JLabel nameLabel = new JLabel("Username");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        nameLabel.setBounds(100, 100, 120, 20);
        c.add(nameLabel);

        tname = new JTextField();
        tname.setFont(new Font("Arial", Font.PLAIN, 15));
        tname.setBounds(230, 100, 200, 25);
        c.add(tname);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        passwordLabel.setBounds(100, 250, 120, 20);
        c.add(passwordLabel);

        tmno = new JPasswordField();
        tmno.setFont(new Font("Arial", Font.PLAIN, 15));
        tmno.setBounds(230, 250, 200, 25);
        c.add(tmno);

        sub = new JButton("Submit");
        sub.setBounds(150, 450, 120, 30);
        sub.addActionListener(this);
        c.add(sub);

        newUserBtn = new JButton("New User");
        newUserBtn.setBounds(300, 450, 120, 30);
        newUserBtn.addActionListener(this);
        c.add(newUserBtn);

        forgotPassBtn = new JButton("Forgot Password");
        forgotPassBtn.setBounds(450, 450, 160, 30);
        forgotPassBtn.addActionListener(this);
        c.add(forgotPassBtn);

        setVisible(true);
    }

    public String getUsername() {
        return username;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == sub) {

            username = tname.getText().trim();
            String password = new String(tmno.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter all fields");
                return;
            }

            sub.setEnabled(false);

            new Thread(() -> {
                try (Connection conn = DBConnection.getConnection();
                     PreparedStatement ps = conn.prepareStatement(
                         "SELECT * FROM users WHERE UserName=? AND UserPassword=?")) {

                    ps.setString(1, username);
                    ps.setString(2, password);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {
                            SwingUtilities.invokeLater(() -> {
                                JOptionPane.showMessageDialog(this, "Login successful!");
                                dispose();
                                new MainScreenFrame(username);
                            });
                        } else {
                            SwingUtilities.invokeLater(() ->
                                JOptionPane.showMessageDialog(this, "Invalid username or password"));
                        }
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                    SwingUtilities.invokeLater(() ->
                        JOptionPane.showMessageDialog(this,
                            "Database Error:\n" + ex.getMessage()));
                } finally {
                    SwingUtilities.invokeLater(() -> sub.setEnabled(true));
                }

            }).start();
        }

        else if (e.getSource() == newUserBtn) {
            NewUserFrame newUserFrame = new NewUserFrame();
            username = newUserFrame.getUsername();
            dispose();
        }

        else if (e.getSource() == forgotPassBtn) {
            ForgotPassWordFrame forgotPassWordFrame = new ForgotPassWordFrame();
            forgotPassWordFrame.getUsername();
            dispose();
        }
    }
}



public class Login {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
