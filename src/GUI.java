import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// ============================================================
//  1. SPLASH SCREEN
// ============================================================
class Splash {
    JFrame frame;

    Splash() {
        frame = new JFrame();
        frame.setBounds(350, 100, 800, 500);
        frame.setLocationRelativeTo(null);
        frame.setUndecorated(true);
        frame.setLayout(null);

        ImageIcon icon = new ImageIcon(getClass().getResource("/image/logoo.png"));
        JLabel logo = new JLabel(icon);
        logo.setBounds(0, 0, 800, 500);
        frame.add(logo);
        frame.setVisible(true);

        Timer timer = new Timer(4000, e -> {
            frame.dispose();
            new SelectionScreen();
        });
        timer.setRepeats(false);
        timer.start();
    }
}

// ============================================================
//  2. SELECTION SCREEN
// ============================================================
class SelectionScreen implements ActionListener {
    JFrame frame;
    JButton adminBtn, clientBtn;

    SelectionScreen() {
        frame = new JFrame("The Regal Monarch Bank Limited - Portal Selection");
        frame.setBounds(350, 100, 800, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(255, 255, 235));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon bgIcon = new ImageIcon(getClass().getResource("/image/bank.jpg"));
        JLabel bgLabel = new JLabel(bgIcon);
        bgLabel.setBounds(0, 0, 800, 458);
        bgLabel.setLayout(null);
        frame.add(bgLabel);

        JLabel prompt = new JLabel("WELCOME", JLabel.CENTER);
        prompt.setBounds(296, 150, 200, 50);
        prompt.setFont(new Font("Segoe UI", Font.BOLD, 25));
        prompt.setOpaque(true);
        prompt.setBackground(new Color(200, 200, 200, 180));
        bgLabel.add(prompt);

        JLabel prompt1 = new JLabel("TO THE BANK OF FUTURE", JLabel.CENTER);
        prompt1.setBounds(240, 210, 300, 40);
        prompt1.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        prompt1.setOpaque(true);
        prompt1.setBackground(new Color(200, 200, 200, 180));
        bgLabel.add(prompt1);

        adminBtn = new JButton("ADMIN");
        adminBtn.setBounds(150, 290, 230, 50);
        stylePortalBtn(adminBtn, new Color(44, 62, 80));

        clientBtn = new JButton("CLIENT");
        clientBtn.setBounds(420, 290, 230, 50);
        stylePortalBtn(clientBtn, new Color(41, 128, 185));

        JButton exitBtn = new JButton("EXIT");
        exitBtn.setBounds(350, 380, 100, 40);
        exitBtn.setBackground(new Color(192, 57, 43));
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        exitBtn.addActionListener(e -> System.exit(0));

        bgLabel.add(adminBtn);
        bgLabel.add(clientBtn);
        bgLabel.add(exitBtn);

        frame.setVisible(true);
    }

    private void stylePortalBtn(JButton b, Color c) {
        b.setFont(new Font("Segoe UI", Font.BOLD, 16));
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(new LineBorder(Color.BLACK, 1, true));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        frame.dispose();
        if (e.getSource() == adminBtn) new Login("ADMIN");
        else new Login("CLIENT");
    }
}

// ============================================================
//  3. LOGIN SCREEN
// ============================================================
class Login implements ActionListener {
    JFrame frame;
    JTextField idField;
    JPasswordField passField;
    JButton loginBtn, backBtn;
    String mode;

    Login(String mode) {
        this.mode = mode;
        frame = new JFrame(mode + " Secure Login");
        frame.setBounds(350, 100, 800, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon bgIcon = new ImageIcon(getClass().getResource("/image/bank.jpg"));
        JLabel bgLabel = new JLabel(bgIcon);
        bgLabel.setBounds(0, 0, 800, 458);
        bgLabel.setLayout(null);
        frame.add(bgLabel);

        JLabel title = new JLabel(mode + " AUTHENTICATION", JLabel.CENTER);
        title.setBounds(210, 40, 400, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setOpaque(true);
        title.setBackground(new Color(255, 255, 255, 150));
        bgLabel.add(title);

        Font labelFont  = new Font("Segoe UI", Font.BOLD, 14);
        LineBorder border = new LineBorder(new Color(189, 195, 199), 1, true);

        String labelText = mode.equals("ADMIN") ? "ADMIN ID" : "CLIENT CNIC";
        JLabel lId = new JLabel(labelText);
        lId.setBounds(250, 130, 200, 20);
        lId.setFont(labelFont);
        bgLabel.add(lId);

        idField = new JTextField();
        idField.setBounds(250, 155, 300, 45);
        idField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        idField.setBorder(BorderFactory.createCompoundBorder(
                border, BorderFactory.createEmptyBorder(5, 15, 5, 15)));
        bgLabel.add(idField);

        JLabel lPass = new JLabel("PASSWORD");
        lPass.setBounds(250, 220, 150, 20);
        lPass.setFont(labelFont);
        bgLabel.add(lPass);

        passField = new JPasswordField();
        passField.setBounds(250, 245, 300, 45);
        passField.setBorder(BorderFactory.createCompoundBorder(
                border, BorderFactory.createEmptyBorder(5, 15, 5, 15)));
        bgLabel.add(passField);

        loginBtn = new JButton("SIGN IN");
        loginBtn.setBounds(250, 320, 300, 50);
        loginBtn.setBackground(new Color(39, 174, 96));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        loginBtn.addActionListener(this);
        bgLabel.add(loginBtn);

        // Client hint label
        if (mode.equals("CLIENT")) {
            JLabel hint = new JLabel("Enter your CNIC and account password", JLabel.CENTER);
            hint.setBounds(210, 375, 400, 20);
            hint.setFont(new Font("Segoe UI", Font.ITALIC, 12));
            hint.setForeground(Color.WHITE);
            bgLabel.add(hint);
        }

        backBtn = new JButton("↩ Back to Menu");
        backBtn.setBounds(325, 410, 150, 35);
        backBtn.setBackground(new Color(97, 0, 0));
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(ev -> { frame.dispose(); new SelectionScreen(); });
        bgLabel.add(backBtn);

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String id   = idField.getText().trim();
        String pass = new String(passField.getPassword()).trim();

        if (mode.equals("ADMIN")) {
            // ── Admin: hardcoded credentials ──
            if (id.equals("admin") && pass.equals("admin123")) {
                frame.dispose();
                new Admin();
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Admin Credentials!\n" +
                        "ID: admin  |  Password: admin123");
            }
        } else {
            // ── Client: verify against AccountFile ──
            if (id.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter CNIC and Password!");
                return;
            }
            ArrayList<Account> list = AccountFile.read();
            boolean found = false;
            for (Account a : list) {
                if (a.cnic.equals(id) && a.password.equals(pass)) {
                    found = true;
                    frame.dispose();
                    new Client(a.cnic);
                    break;
                }
            }
            if (!found) {
                JOptionPane.showMessageDialog(frame,
                        "Invalid CNIC or Password!\n" +
                                "Please contact admin if you haven't registered yet.");
            }
        }
    }
}

// ============================================================
//  MAIN
// ============================================================
public class GUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Splash::new);
    }
}