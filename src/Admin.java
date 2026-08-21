import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// ============================================================
//  ADMIN MAIN PANEL
// ============================================================
class Admin implements ActionListener {
    JFrame frame;
    Container c;
    JButton back, b8, bu, bo, b1, b2, b3;

    Admin() {
        frame = new JFrame("The REGAL MONARCH Bank Limited - Admin");
        frame.setBounds(350, 100, 800, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        c = frame.getContentPane();
        c.setLayout(null);
        showAdminPanel();
        frame.setVisible(true);
    }

    // ==========================================================
    //  MAIN ADMIN PANEL
    // ==========================================================
    void showAdminPanel() {
        c.removeAll();

        JLabel bgLabel = makeBg();

        JLabel title = new JLabel("ADMIN CONTROL PANEL", JLabel.CENTER);
        title.setBounds(200, 30, 400, 45);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setOpaque(true);
        title.setBackground(new Color(255, 255, 255, 180));
        bgLabel.add(title);

        b8 = makeBtn("Founder and CEO", 150, 110);
        b1 = makeBtn("Register Client",  450, 110);
        bu = makeBtn("Managers",          150, 200);
        b2 = makeBtn("Remove Client",     450, 200);
        bo = makeBtn("Staff",             150, 290);
        b3 = makeBtn("Bank Management",   450, 290);

        back = new JButton(" Back to Login");
        back.setBounds(320, 350, 160, 38);
        back.setBackground(new Color(97, 0, 0));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 13));
        back.addActionListener(this);
        bgLabel.add(back);

        for (JButton b : new JButton[]{b8, bu, bo, b1, b2, b3})
            bgLabel.add(b);

        c.revalidate();
        c.repaint();
    }

    // ==========================================================
    //  SHARED HELPERS
    // ==========================================================
    JLabel makeBg() {
        ImageIcon bgIcon = new ImageIcon(getClass().getResource("/image/bank.jpg"));
        Image scaled = bgIcon.getImage().getScaledInstance(800, 470, Image.SCALE_SMOOTH);
        JLabel bg = new JLabel(new ImageIcon(scaled));
        bg.setBounds(0, 0, 800, 470);
        bg.setLayout(null);
        c.add(bg);
        return bg;
    }

    JLabel makeTitle(JLabel bg, String text) {
        JLabel t = new JLabel(text, JLabel.CENTER);
        t.setBounds(150, 18, 500, 40);
        t.setFont(new Font("Segoe UI", Font.BOLD, 22));
        t.setOpaque(true);
        t.setBackground(new Color(255, 255, 255, 180));
        bg.add(t);
        return t;
    }

    void addBackBtn(JLabel bg) {
        JButton b = new JButton("Back to Panel");
        b.setBounds(320, 415, 160, 35);
        b.setBackground(new Color(97, 0, 0));
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.addActionListener(ev -> showAdminPanel());
        bg.add(b);
    }

    JPanel makeWhitePanel(int x, int y, int w, int h) {
        JPanel p = new JPanel(null);
        p.setBounds(x, y, w, h);
        p.setBackground(new Color(255, 255, 255, 215));
        p.setBorder(new LineBorder(new Color(200, 200, 200), 1, true));
        return p;
    }

    void styleTable(JTable t) {
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setRowHeight(28);
        t.setEnabled(false);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        t.getTableHeader().setBackground(new Color(44, 62, 80));
        t.getTableHeader().setForeground(Color.WHITE);
        t.setGridColor(new Color(210, 210, 210));
        t.setBackground(new Color(255, 255, 255, 220));
    }

    JButton makeBtn(String text, int x, int y) {
        JButton b = new JButton(text);
        b.setBounds(x, y, 200, 42);
        b.setFont(new Font("Calibri", Font.BOLD, 15));
        b.setBackground(new Color(189,183,183));
        b.setFocusPainted(false);
        b.setBorder(new LineBorder(new Color(189, 183, 183, 255), 1, true));
        b.addActionListener(this);
        return b;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if      (src == back) { frame.dispose(); new Login("ADMIN"); }
        else if (src == b8)   showFounder();
        else if (src == bu)   showManagers();
        else if (src == bo)   showStaff();
        else if (src == b1)   showRegisterClient();
        else if (src == b2)   showRemoveClient();
        else if (src == b3)   showBankManagement();
    }

    // ==========================================================
    //  1. FOUNDER & CEO
    // ==========================================================
    void showFounder() {
        c.removeAll();
        JLabel bg = makeBg();
        makeTitle(bg, "FOUNDER & CEO");
        addBackBtn(bg);

        JPanel panel = makeWhitePanel(170, 72, 460, 340);
        bg.add(panel);

        String[][] info = {
                {"Name",       "MOAZZAM ALI"},
                {"Title",      "Founder & Chief Executive Officer"},
                {"Experience", "25+ Years in Banking Sector"},
                {"Education",  "MBA – Harvard Business School"},
                {"Established","2004"},
                {"Motto",      "Banking for Every Pakistani"}
        };
        int y = 18;
        for (String[] row : info) {
            JLabel lbl = new JLabel("<html><b>" + row[0] + ":&nbsp;</b>" + row[1] + "</html>");
            lbl.setBounds(25, y, 415, 28);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            panel.add(lbl);
            JSeparator sep = new JSeparator();
            sep.setBounds(15, y + 30, 430, 1);
            panel.add(sep);
            y += 50;
        }

        c.revalidate(); c.repaint();
    }

    // ==========================================================
    //  2. MANAGERS
    // ==========================================================
    void showManagers() {
        c.removeAll();
        JLabel bg = makeBg();
        makeTitle(bg, "BANK MANAGERS");
        addBackBtn(bg);

        String[][] data = {
                {"Ms. Mahrukh Niazi", "CEO Secretary", "25 Years"},
                {"Ms. Sheikh Ibrahim", "Finance Manager",    "8 Years"},
                {"Mr. Muhammad Ali",  "IT Manager",         "12 Years"},
                {"Mr. Alishba Ghori",   "Security Manager",   "15 Years"}
        };
        String[] cols = {"Name", "Designation", "Experience"};

        JTable table = new JTable(data, cols);
        styleTable(table);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(80, 75, 640, 155);
        bg.add(sp);

        c.revalidate(); c.repaint();
    }

    // ==========================================================
    //  3. STAFF
    // ==========================================================
    void showStaff() {
        c.removeAll();
        JLabel bg = makeBg();
        makeTitle(bg, "MAIN BRANCH LAHORE – STAFF");
        addBackBtn(bg);

        String[][] data = {
                {"Shayan", "Teller",           "Front desk cash handling"},
                {"Bilal", "Customer Support", "Client queries & assistance"},
                {"Hira",  "Accounts Officer", "Account operations"},
                {"Saad",  "Customer Support", "Client queries & assistance"}
        };
        String[] cols = {"Name", "Role", "Responsibility"};

        JTable table = new JTable(data, cols);
        styleTable(table);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(80, 75, 640, 155);
        bg.add(sp);

        c.revalidate(); c.repaint();
    }

    // ==========================================================
    //  4. REGISTER CLIENT
    // ==========================================================
    void showRegisterClient() {
        c.removeAll();
        JLabel bg = makeBg();
        makeTitle(bg, "REGISTER NEW CLIENT");
        addBackBtn(bg);

        JPanel panel = makeWhitePanel(100, 68, 600, 355);
        bg.add(panel);

        String[] labels = {
                "Full Name", "CNIC (xxxxx-xxxxxxx-x)",
                "Phone No",  "Address",
                "Account Type (Savings/Current)", "Initial Balance (Rs.)",
                "Password"
        };
        JTextField[] fields = new JTextField[labels.length];

        // 2-column layout
        int[] xs = {20, 310};
        int y = 18;
        for (int i = 0; i < labels.length; i++) {
            int col = (i < 6) ? i % 2 : 0;
            int row = (i < 6) ? i / 2 : 3;
            int px = xs[col];
            int py = (i < 6) ? y + row * 72 : y + 3 * 72;

            JLabel lbl = new JLabel(labels[i] + ":");
            lbl.setBounds(px, py, 270, 20);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
            panel.add(lbl);

            fields[i] = (i == 6) ? new JPasswordField() : new JTextField();
            fields[i].setBounds(px, py + 22, (i == 6) ? 560 : 265, 30);
            fields[i].setFont(new Font("Segoe UI", Font.PLAIN, 13));
            panel.add(fields[i]);
        }

        JButton reg = new JButton("✔ Register");
        reg.setBounds(130, 310, 140, 34);
        reg.setBackground(new Color(39, 174, 96));
        reg.setForeground(Color.WHITE);
        reg.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panel.add(reg);

        JButton clr = new JButton("✖ Clear");
        clr.setBounds(330, 310, 140, 34);
        clr.setBackground(new Color(44, 62, 80));
        clr.setForeground(Color.WHITE);
        clr.setFont(new Font("Segoe UI", Font.BOLD, 13));
        clr.addActionListener(ev -> { for (JTextField f : fields) f.setText(""); });
        panel.add(clr);

        reg.addActionListener(ev -> {
            try {
                String name    = fields[0].getText().trim();
                String cnic    = fields[1].getText().trim();
                String phone   = fields[2].getText().trim();
                String address = fields[3].getText().trim();
                String type    = fields[4].getText().trim();
                double balance = Double.parseDouble(fields[5].getText().trim());
                String pass    = fields[6].getText().trim();

                if (name.isEmpty() || cnic.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill all fields!"); return;
                }
                ArrayList<Account> list = AccountFile.read();
                for (Account a : list) {
                    if (a.cnic.equals(cnic)) {
                        JOptionPane.showMessageDialog(frame, "CNIC already registered!"); return;
                    }
                }
                int accNo = AccountFile.nextAccNo();
                list.add(new Account(accNo, name, cnic, phone, address, type, balance, pass));
                AccountFile.write(list);
                JOptionPane.showMessageDialog(frame,
                        "✔ Client Registered!\nAccount No: " + accNo + "\nName: " + name);
                showAdminPanel();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid balance amount!");
            }
        });

        c.revalidate(); c.repaint();
    }

    // ==========================================================
    //  5. REMOVE CLIENT
    // ==========================================================
    void showRemoveClient() {
        c.removeAll();
        JLabel bg = makeBg();
        makeTitle(bg, "REMOVE CLIENT");
        addBackBtn(bg);

        ArrayList<Account> list = AccountFile.read();
        String[] cols = {"Acc No", "Name", "CNIC", "Balance"};
        Object[][] data = new Object[list.size()][4];
        for (int i = 0; i < list.size(); i++) {
            Account a = list.get(i);
            data[i] = new Object[]{a.accNo, a.name, a.cnic,
                    "Rs. " + String.format("%.2f", a.balance)};
        }

        JTable table = new JTable(data, cols);
        styleTable(table);
        table.setEnabled(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(60, 72, 680, 195);
        bg.add(sp);

        JLabel lbl = new JLabel("Account No:");
        lbl.setBounds(60, 278, 110, 22);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(Color.WHITE);
        bg.add(lbl);

        JTextField accField = new JTextField();
        accField.setBounds(60, 300, 190, 32);
        accField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        bg.add(accField);

        JButton del = new JButton("Remove");
        del.setBounds(265, 300, 130, 32);
        del.setBackground(new Color(192, 57, 43));
        del.setForeground(Color.WHITE);
        del.setFont(new Font("Segoe UI", Font.BOLD, 13));
        bg.add(del);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) accField.setText(table.getValueAt(row, 0).toString());
            }
        });

        del.addActionListener(ev -> {
            try {
                int no = Integer.parseInt(accField.getText().trim());
                int ok = JOptionPane.showConfirmDialog(frame,
                        "Remove account " + no + "? Cannot be undone.",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (ok != JOptionPane.YES_OPTION) return;
                ArrayList<Account> updated = AccountFile.read();
                if (updated.removeIf(a -> a.accNo == no)) {
                    AccountFile.write(updated);
                    JOptionPane.showMessageDialog(frame, "Account removed.");
                    showRemoveClient();
                } else {
                    JOptionPane.showMessageDialog(frame, "Account not found!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter valid account number!");
            }
        });

        c.revalidate(); c.repaint();
    }

    // ==========================================================
    //  6. BANK MANAGEMENT
    // ==========================================================
    void showBankManagement() {
        c.removeAll();
        JLabel bg = makeBg();
        makeTitle(bg, "BANK MANAGEMENT OVERVIEW");
        addBackBtn(bg);

        ArrayList<Account> list = AccountFile.read();
        double sum = list.stream().mapToDouble(a -> a.balance).sum();

        JPanel stats = new JPanel(new GridLayout(1, 2));
        stats.setBounds(60, 68, 680, 40);
        stats.setBackground(new Color(44, 62, 80));
        JLabel s1 = new JLabel("  Total Clients: " + list.size());
        JLabel s2 = new JLabel("Total Deposits: Rs. " + String.format("%.2f", sum) + "  ", JLabel.RIGHT);
        s1.setFont(new Font("Segoe UI", Font.BOLD, 13)); s1.setForeground(Color.WHITE);
        s2.setFont(new Font("Segoe UI", Font.BOLD, 13)); s2.setForeground(new Color(46, 213, 115));
        stats.add(s1); stats.add(s2);
        bg.add(stats);

        String[] cols = {"Acc No", "Name", "CNIC", "Phone", "Type", "Balance"};
        Object[][] data = new Object[list.size()][6];
        for (int i = 0; i < list.size(); i++) {
            Account a = list.get(i);
            data[i] = new Object[]{a.accNo, a.name, a.cnic, a.phone, a.accountType,
                    "Rs. " + String.format("%.2f", a.balance)};
        }

        JTable table = new JTable(data, cols);
        styleTable(table);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(60, 115, 680, 310);
        bg.add(sp);

        c.revalidate(); c.repaint();
    }
}

// keep for compile compatibility
class Managers { Managers(Container c) {} }
class Staff     { Staff(Container c)     {} }