import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
class ForgotPassWordFrame
    extends JFrame
    implements ActionListener {

    private Container c;
    private JLabel title;
    private JLabel name;
    private JTextField tname;
    private JLabel mno;
    private JTextField tmno;
    private JLabel dob; 
    private JComboBox date;
    private JComboBox month;
    private JComboBox year;
    private JCheckBox term;
    private JButton sub;
    private JButton login;
    private JButton new_user;
    private JTextArea tout;
    private JLabel res;
    private JTextArea resadd;
    private String username;

    private String dates[]
        = { "1", "2", "3", "4", "5",
            "6", "7", "8", "9", "10",
            "11", "12", "13", "14", "15",
            "16", "17", "18", "19", "20",
            "21", "22", "23", "24", "25",
            "26", "27", "28", "29", "30",
            "31" };
    private String months[]
        = { "Jan", "feb", "Mar", "Apr",
            "May", "Jun", "July", "Aug",
            "Sup", "Oct", "Nov", "Dec" };
    private String years[]
        = { "1995", "1996", "1997", "1998",
            "1999", "2000", "2001", "2002",
            "2003", "2004", "2005", "2006",
            "2007", "2008", "2009", "2010",
            "2011", "2012", "2013", "2014",
            "2015", "2016", "2017", "2018",
            "2019" }; 

    public ForgotPassWordFrame()
    {
        setTitle("Forgot PassWord Form");
        setBounds(300, 90, 900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        c = getContentPane();
        c.setLayout(null);

        title = new JLabel("Forgot PassWord Form");
        title.setFont(new Font("Arial", Font.PLAIN, 30));
        title.setSize(300, 30);
        title.setLocation(300, 30);
        c.add(title);

        name = new JLabel("Name");
        name.setFont(new Font("Arial", Font.PLAIN, 20));
        name.setSize(100, 20);
        name.setLocation(100, 100);
        c.add(name);

        tname = new JTextField();
        tname.setFont(new Font("Arial", Font.PLAIN, 15));
        tname.setSize(190, 20);
        tname.setLocation(200, 100);
        c.add(tname);

        dob = new JLabel("DOB");
        dob.setFont(new Font("Arial", Font.PLAIN, 20));
        dob.setSize(100, 20);
        dob.setLocation(100, 150);
        c.add(dob);

        date = new JComboBox(dates);
        date.setFont(new Font("Arial", Font.PLAIN, 15));
        date.setSize(50, 20);
        date.setLocation(190, 150);
        c.add(date);

        month = new JComboBox(months);
        month.setFont(new Font("Arial", Font.PLAIN, 15));
        month.setSize(60, 20);
        month.setLocation(250, 150);
        c.add(month);

        year = new JComboBox(years);
        year.setFont(new Font("Arial", Font.PLAIN, 15));
        year.setSize(60, 20);
        year.setLocation(320, 150);
        c.add(year);
        mno = new JLabel("New Password");
        mno.setFont(new Font("Arial", Font.PLAIN, 20));
        mno.setSize(100, 20);
        mno.setLocation(100, 250);
        c.add(mno);

        tmno = new JTextField();
        tmno.setFont(new Font("Arial", Font.PLAIN, 15));
        tmno.setSize(150, 20);
        tmno.setLocation(200, 250);
        c.add(tmno);

        sub = new JButton("Submit");
        sub.setFont(new Font("Arial", Font.PLAIN, 15));
        sub.setSize(100, 20);
        sub.setLocation(150, 450);
        sub.addActionListener(this);
        c.add(sub);

        new_user = new JButton("New User");
        new_user.setFont(new Font("Arial", Font.PLAIN, 15));
        new_user.setSize(100, 20);
        new_user.setLocation(270, 450);
        new_user.addActionListener(this);
        c.add(new_user);

        login = new JButton("Login");
        login.setFont(new Font("Arial", Font.PLAIN, 15));
        login.setSize(100, 20);
        login.setLocation(390, 450);
        login.addActionListener(this);
        c.add(login);

        setVisible(true);
    }

    public String getUsername() {
        return username;
    }
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == sub) {
                if (e.getSource() == sub) {

    username = tname.getText().trim();
    String newPassword = tmno.getText().trim();

    String dobValue =
            year.getSelectedItem() + "-" +
            (month.getSelectedIndex() + 1) + "-" +
            date.getSelectedItem();

    if (username.isEmpty() || newPassword.isEmpty()) {
        JOptionPane.showMessageDialog(this, "All fields are required");
        return;
    }

    try {
        Connection conn = DBConnection.getConnection();

        String checkSql =
                "SELECT * FROM users WHERE UserName = ? AND DOB = ?";
        PreparedStatement checkPs =
                conn.prepareStatement(checkSql);

        checkPs.setString(1, username);
        checkPs.setString(2, dobValue);

        ResultSet rs = checkPs.executeQuery();

        if (!rs.next()) {
            JOptionPane.showMessageDialog(
                    this,
                    "User not found or DOB incorrect"
            );
            rs.close();
            checkPs.close();
            conn.close();
            return;
        }

        String updateSql =
                "UPDATE users SET UserPassword = ? WHERE UserName = ?";
        PreparedStatement updatePs =
                conn.prepareStatement(updateSql);

        updatePs.setString(1, newPassword);
        updatePs.setString(2, username);

        updatePs.executeUpdate();

        updatePs.close();
        rs.close();
        checkPs.close();
        conn.close();

        JOptionPane.showMessageDialog(
                this,
                "Password updated successfully!"
        );

        dispose();
        new LoginFrame();

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(
                this,
                "Database error"
        );
    }
}

        }

        else if (e.getSource() == new_user) {
            new NewUserFrame();
            dispose();
        }
        else if (e.getSource() == login){
            new LoginFrame();
            dispose();}
    }
}

public class ForgotPassWord {
    public static void main(String[] args) throws Exception
    {
        ForgotPassWordFrame f = new ForgotPassWordFrame();
    }
}
