import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// ============================================================
//  CLIENT MAIN PANEL
// ============================================================
class Client implements ActionListener {
    JFrame frame;
    String clientCnic;   // logged-in client's CNIC
    JButton back, ba, b9, bb, by, b1;

    Client(String cnic) {
        this.clientCnic = cnic;

        frame = new JFrame("The REGAL MONARCH Bank Limited - Client");
        frame.setBounds(0, 0, 800, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container c = frame.getContentPane();
        c.setLayout(null);

        ImageIcon bgIcon = new ImageIcon(getClass().getResource("/image/bank.jpg"));
        Image scaled = bgIcon.getImage().getScaledInstance(800, 470, Image.SCALE_SMOOTH);
        JLabel bgLabel = new JLabel(new ImageIcon(scaled));
        bgLabel.setBounds(0, 0, 800, 470);
        bgLabel.setLayout(null);
        c.add(bgLabel);

        JLabel title = new JLabel("CLIENT SERVICES", JLabel.CENTER);
        title.setBounds(200, 30, 400, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setOpaque(true);
        title.setBackground(new Color(255, 255, 255, 180));
        bgLabel.add(title);

        // Show logged-in client name
        Account me = findAccount(cnic);
        if (me != null) {
            JLabel welcome = new JLabel("Welcome, " + me.name + "  |  Acc# " + me.accNo, JLabel.CENTER);
            welcome.setBounds(180, 75, 440, 22);
            welcome.setFont(new Font("Segoe UI", Font.ITALIC, 13));
            welcome.setOpaque(true);
            welcome.setBackground(new Color(255, 255, 255, 160));
            bgLabel.add(welcome);
        }

        ba = makeBtn("Check Balance",    150, 120);
        b9 = makeBtn("Deposit",          450, 120);
        bb = makeBtn("Money Withdrawal", 150, 210);
        by = makeBtn("Complaints",       450, 210);
        b1 = makeBtn("Cards",            150, 300);

        back = new JButton("↩ Back to Login");
        back.setBounds(320, 400, 160, 38);
        back.setBackground(new Color(97, 0, 0));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 13));
        back.addActionListener(this);

        for (JButton b : new JButton[]{ba, b9, bb, by, b1, back})
            bgLabel.add(b);

        frame.setVisible(true);
    }

    private JButton makeBtn(String text, int x, int y) {
        JButton b = new JButton(text);
        b.setBounds(x, y, 200, 42);
        b.setFont(new Font("Calibri", Font.BOLD, 15));
        b.setBackground(new Color(189,183,183));
        b.setFocusPainted(false);
        b.setBorder(new LineBorder(new Color(189, 183, 183, 255), 1, true));
        b.addActionListener(this);
        return b;
    }

    private Account findAccount(String cnic) {
        for (Account a : AccountFile.read())
            if (a.cnic.equals(cnic)) return a;
        return null;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == back) {
            frame.dispose();
            new Login("CLIENT");
        } else if (src == ba) {
            new CheckBalanceDialog(frame, clientCnic);
        } else if (src == b9) {
            new DepositDialog(frame, clientCnic);
        } else if (src == bb) {
            new WithdrawalDialog(frame, clientCnic);
        } else if (src == by) {
            new ComplaintsDialog(frame, clientCnic);
        } else if (src == b1) {
            new CardsDialog(frame, clientCnic);
        }
    }
}

// ============================================================
//  1. CHECK BALANCE
// ============================================================
class CheckBalanceDialog extends JDialog {
    CheckBalanceDialog(JFrame parent, String cnic) {
        super(parent, "Account Balance", true);
        setSize(420, 300);
        setLocationRelativeTo(parent);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 245));

        JLabel heading = new JLabel("ACCOUNT BALANCE", JLabel.CENTER);
        heading.setBounds(0, 15, 420, 35);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setForeground(new Color(44, 62, 80));
        add(heading);

        JSeparator sep = new JSeparator();
        sep.setBounds(30, 55, 360, 2);
        add(sep);

        Account acc = null;
        for (Account a : AccountFile.read())
            if (a.cnic.equals(cnic)) { acc = a; break; }

        if (acc != null) {
            String[][] rows = {
                    {"Account No",   String.valueOf(acc.accNo)},
                    {"Account Name", acc.name},
                    {"Account Type", acc.accountType},
                    {"Phone",        acc.phone},
                    {"Balance",      "Rs. " + String.format("%.2f", acc.balance)}
            };
            int y = 65;
            for (String[] row : rows) {
                JLabel l = new JLabel("<html><b>" + row[0] + ": </b>" + row[1] + "</html>");
                l.setBounds(50, y, 340, 26);
                l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                if (row[0].equals("Balance")) l.setForeground(new Color(39, 174, 96));
                add(l);
                y += 34;
            }
        } else {
            JLabel err = new JLabel("Account not found!", JLabel.CENTER);
            err.setBounds(0, 120, 420, 30);
            err.setFont(new Font("Segoe UI", Font.BOLD, 15));
            err.setForeground(Color.RED);
            add(err);
        }

        JButton close = new JButton("Close");
        close.setBounds(155, 248, 110, 32);
        close.setBackground(new Color(97, 0, 0));
        close.setForeground(Color.WHITE);
        close.addActionListener(ev -> dispose());
        add(close);

        setVisible(true);
    }
}

// ============================================================
//  2. DEPOSIT
// ============================================================
class DepositDialog extends JDialog {
    DepositDialog(JFrame parent, String cnic) {
        super(parent, "Deposit Money", true);
        setSize(400, 270);
        setLocationRelativeTo(parent);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 245));

        JLabel heading = new JLabel("DEPOSIT MONEY", JLabel.CENTER);
        heading.setBounds(0, 15, 400, 35);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setForeground(new Color(44, 62, 80));
        add(heading);

        Account acc = null;
        for (Account a : AccountFile.read())
            if (a.cnic.equals(cnic)) { acc = a; break; }

        if (acc == null) {
            JOptionPane.showMessageDialog(parent, "Account not found!");
            dispose(); return;
        }

        final Account myAcc = acc;

        JLabel cur = new JLabel("Current Balance: Rs. " + String.format("%.2f", acc.balance));
        cur.setBounds(40, 62, 320, 25);
        cur.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cur.setForeground(new Color(39, 174, 96));
        add(cur);

        JLabel lbl = new JLabel("Enter Amount to Deposit:");
        lbl.setBounds(40, 100, 220, 22);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        add(lbl);

        JTextField amtField = new JTextField();
        amtField.setBounds(40, 125, 320, 35);
        amtField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(amtField);

        JButton dep = new JButton("Deposit");
        dep.setBounds(80, 180, 110, 35);
        dep.setBackground(new Color(39, 174, 96));
        dep.setForeground(Color.WHITE);
        dep.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(dep);

        JButton cancel = new JButton("Cancel");
        cancel.setBounds(210, 180, 110, 35);
        cancel.setBackground(new Color(97, 0, 0));
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancel.addActionListener(ev -> dispose());
        add(cancel);

        dep.addActionListener(ev -> {
            try {
                double amt = Double.parseDouble(amtField.getText().trim());
                if (amt <= 0) { JOptionPane.showMessageDialog(this, "Amount must be > 0"); return; }

                ArrayList<Account> list = AccountFile.read();
                for (Account a : list) {
                    if (a.cnic.equals(cnic)) {
                        a.balance += amt;
                        AccountFile.write(list);
                        JOptionPane.showMessageDialog(this,
                                "Rs. " + String.format("%.2f", amt) + " Deposited!\n" +
                                        "New Balance: Rs. " + String.format("%.2f", a.balance));
                        dispose();
                        return;
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!");
            }
        });

        setVisible(true);
    }
}

// ============================================================
//  3. WITHDRAWAL
// ============================================================
class WithdrawalDialog extends JDialog {
    WithdrawalDialog(JFrame parent, String cnic) {
        super(parent, "Money Withdrawal", true);
        setSize(400, 280);
        setLocationRelativeTo(parent);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 245));

        JLabel heading = new JLabel("MONEY WITHDRAWAL", JLabel.CENTER);
        heading.setBounds(0, 15, 400, 35);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setForeground(new Color(44, 62, 80));
        add(heading);

        Account acc = null;
        for (Account a : AccountFile.read())
            if (a.cnic.equals(cnic)) { acc = a; break; }

        if (acc == null) {
            JOptionPane.showMessageDialog(parent, "Account not found!");
            dispose(); return;
        }

        JLabel cur = new JLabel("Current Balance: Rs. " + String.format("%.2f", acc.balance));
        cur.setBounds(40, 62, 320, 25);
        cur.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cur.setForeground(new Color(39, 174, 96));
        add(cur);

        JLabel lbl = new JLabel("Enter Amount to Withdraw:");
        lbl.setBounds(40, 100, 220, 22);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        add(lbl);

        JTextField amtField = new JTextField();
        amtField.setBounds(40, 125, 320, 35);
        amtField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(amtField);

        JButton wit = new JButton("Withdraw");
        wit.setBounds(80, 182, 110, 35);
        wit.setBackground(new Color(192, 57, 43));
        wit.setForeground(Color.WHITE);
        wit.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(wit);

        JButton cancel = new JButton("Cancel");
        cancel.setBounds(210, 182, 110, 35);
        cancel.setBackground(new Color(97, 0, 0));
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancel.addActionListener(ev -> dispose());
        add(cancel);

        wit.addActionListener(ev -> {
            try {
                double amt = Double.parseDouble(amtField.getText().trim());
                if (amt <= 0) { JOptionPane.showMessageDialog(this, "Amount must be > 0"); return; }

                ArrayList<Account> list = AccountFile.read();
                for (Account a : list) {
                    if (a.cnic.equals(cnic)) {
                        if (a.balance < amt) {
                            JOptionPane.showMessageDialog(this, "Insufficient Balance!\nAvailable: Rs. " + a.balance);
                            return;
                        }
                        a.balance -= amt;
                        AccountFile.write(list);
                        JOptionPane.showMessageDialog(this,
                                "Rs. " + String.format("%.2f", amt) + " Withdrawn!\n" +
                                        "Remaining Balance: Rs. " + String.format("%.2f", a.balance));
                        dispose();
                        return;
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!");
            }
        });

        setVisible(true);
    }
}

// ============================================================
//  4. COMPLAINTS
// ============================================================
class ComplaintsDialog extends JDialog {
    ComplaintsDialog(JFrame parent, String cnic) {
        super(parent, "Submit Complaint", true);
        setSize(460, 340);
        setLocationRelativeTo(parent);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 245));

        JLabel heading = new JLabel("SUBMIT A COMPLAINT", JLabel.CENTER);
        heading.setBounds(0, 12, 460, 35);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setForeground(new Color(44, 62, 80));
        add(heading);

        JLabel lbl1 = new JLabel("Complaint Category:");
        lbl1.setBounds(40, 60, 200, 22);
        lbl1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        add(lbl1);

        String[] cats = {"Transaction Issue", "Card Issue", "Account Access",
                "Loan Query", "Other"};
        JComboBox<String> catBox = new JComboBox<>(cats);
        catBox.setBounds(40, 83, 375, 32);
        catBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        add(catBox);

        JLabel lbl2 = new JLabel("Describe your complaint:");
        lbl2.setBounds(40, 125, 220, 22);
        lbl2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        add(lbl2);

        JTextArea area = new JTextArea();
        area.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        JScrollPane sp = new JScrollPane(area);
        sp.setBounds(40, 148, 375, 100);
        add(sp);

        JButton submit = new JButton("Submit");
        submit.setBounds(100, 262, 110, 35);
        submit.setBackground(new Color(39, 174, 96));
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(submit);

        JButton cancel = new JButton("Cancel");
        cancel.setBounds(250, 262, 110, 35);
        cancel.setBackground(new Color(97, 0, 0));
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancel.addActionListener(ev -> dispose());
        add(cancel);

        submit.addActionListener(ev -> {
            String text = area.getText().trim();
            if (text.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please describe your complaint!");
                return;
            }
            String category = (String) catBox.getSelectedItem();
            JOptionPane.showMessageDialog(this,
                    "Complaint Submitted Successfully!\n" +
                            "Category: " + category + "\n" +
                            "Our team will contact you within 24 hours.");
            dispose();
        });

        setVisible(true);
    }
}

// ============================================================
//  5. CARDS
// ============================================================
class CardsDialog extends JDialog {
    CardsDialog(JFrame parent, String cnic) {
        super(parent, "Card Services", true);
        setSize(440, 340);
        setLocationRelativeTo(parent);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 245));

        JLabel heading = new JLabel("CARD SERVICES", JLabel.CENTER);
        heading.setBounds(0, 12, 440, 35);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setForeground(new Color(44, 62, 80));
        add(heading);

        Account acc = null;
        for (Account a : AccountFile.read())
            if (a.cnic.equals(cnic)) { acc = a; break; }

        if (acc == null) {
            JOptionPane.showMessageDialog(parent, "Account not found!");
            dispose(); return;
        }

        final Account myAcc = acc;

        JLabel info = new JLabel("Account: " + acc.accNo + "  |  Name: " + acc.name);
        info.setBounds(30, 58, 380, 22);
        info.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        add(info);

        JLabel lbl = new JLabel("Select Card Type:");
        lbl.setBounds(30, 92, 200, 22);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        add(lbl);

        String[][] cards = {
                {"ATM Card",    "Free – Instant issuance",          "3 - 5 working days"},
                {"Debit Card",  "Rs. 500/year – Visa/Mastercard",   "5 - 7 working days"},
                {"Credit Card", "Rs. 2000/year – Credit limit given","7 - 10 working days"}
        };

        JRadioButton[] rbs = new JRadioButton[cards.length];
        ButtonGroup bg = new ButtonGroup();
        int y = 118;
        for (int i = 0; i < cards.length; i++) {
            rbs[i] = new JRadioButton("<html><b>" + cards[i][0] + "</b> — " +
                    cards[i][1] + "<br><i>Delivery: " + cards[i][2] + "</i></html>");
            rbs[i].setBounds(30, y, 380, 50);
            rbs[i].setFont(new Font("Segoe UI", Font.PLAIN, 13));
            rbs[i].setBackground(new Color(245, 245, 245));
            bg.add(rbs[i]);
            add(rbs[i]);
            y += 55;
        }
        rbs[0].setSelected(true);

        JButton apply = new JButton("Apply for Card");
        apply.setBounds(80, 280, 140, 35);
        apply.setBackground(new Color(39, 174, 96));
        apply.setForeground(Color.WHITE);
        apply.setFont(new Font("Segoe UI", Font.BOLD, 13));
        add(apply);

        JButton cancel = new JButton("Cancel");
        cancel.setBounds(240, 280, 110, 35);
        cancel.setBackground(new Color(97, 0, 0));
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        cancel.addActionListener(ev -> dispose());
        add(cancel);

        apply.addActionListener(ev -> {
            String chosen = "";
            String delivery = "";
            for (int i = 0; i < rbs.length; i++) {
                if (rbs[i].isSelected()) { chosen = cards[i][0]; delivery = cards[i][2]; break; }
            }
            JOptionPane.showMessageDialog(this,
                    chosen + " Applied Successfully!\n" +
                            "Account: " + myAcc.accNo + "\n" +
                            "Name: " + myAcc.name + "\n" +
                            "Expected Delivery: " + delivery);
            dispose();
        });

        setVisible(true);
    }
}

// ============================================================
//  Keep old classes for backward compatibility
// ============================================================
class Withdrawal {
    Withdrawal(JFrame parent) {
        String no  = JOptionPane.showInputDialog(parent, "Account No");
        String amt = JOptionPane.showInputDialog(parent, "Amount");
        if (no == null || amt == null) return;
        ArrayList<Account> list = AccountFile.read();
        for (Account a : list) {
            if (a.accNo == Integer.parseInt(no)) {
                a.balance -= Double.parseDouble(amt);
                AccountFile.write(list);
                JOptionPane.showMessageDialog(parent, "Amount Withdrawn");
                return;
            }
        }
        JOptionPane.showMessageDialog(parent, "Account Not Found");
    }
}
class Deposit {
    Deposit(JFrame parent) {
        String no  = JOptionPane.showInputDialog(parent, "Account No");
        String amt = JOptionPane.showInputDialog(parent, "Amount");
        if (no == null || amt == null) return;
        ArrayList<Account> list = AccountFile.read();
        for (Account a : list) {
            if (a.accNo == Integer.parseInt(no)) {
                a.balance += Double.parseDouble(amt);
                AccountFile.write(list);
                JOptionPane.showMessageDialog(parent, "Amount Deposited");
                return;
            }
        }
        JOptionPane.showMessageDialog(parent, "Account Not Found");
    }
}
class Cards {
    Cards(JFrame parent) {
        String[] options = {"ATM Card", "Debit Card", "Credit Card"};
        String choice = (String) JOptionPane.showInputDialog(parent, "Select Card Type",
                "Cards", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        if (choice == null) return;
        String accNo = JOptionPane.showInputDialog(parent, "Enter Account No");
        ArrayList<Account> list = AccountFile.read();
        for (Account a : list) {
            if (a.accNo == Integer.parseInt(accNo)) {
                JOptionPane.showMessageDialog(parent,
                        choice + " Issued\nAccount: " + a.accNo + "\nName: " + a.name);
                return;
            }
        }
        JOptionPane.showMessageDialog(parent, "Account Not Found");
    }
}