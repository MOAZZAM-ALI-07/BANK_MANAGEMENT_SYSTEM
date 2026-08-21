import java.io.*;
import java.util.ArrayList;

// ============================================================
//  Account Model
// ============================================================
class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    int    accNo;
    String name;
    String cnic;
    String phone;
    String address;
    String accountType;   // Savings / Current
    double balance;
    String password;

    Account(int accNo, String name, String cnic, String phone,
            String address, String accountType, double balance, String password) {
        this.accNo       = accNo;
        this.name        = name;
        this.cnic        = cnic;
        this.phone       = phone;
        this.address     = address;
        this.accountType = accountType;
        this.balance     = balance;
        this.password    = password;
    }

    @Override
    public String toString() {
        return accNo + " | " + name + " | " + cnic + " | Rs." + balance;
    }
}

// ============================================================
//  File-based persistence  (accounts.dat)
// ============================================================
class AccountFile {

    private static final String FILE = "accounts.dat";

    @SuppressWarnings("unchecked")
    static ArrayList<Account> read() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE))) {
            return (ArrayList<Account>) in.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    static void write(ArrayList<Account> list) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE))) {
            out.writeObject(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Generate next unique account number */
    static int nextAccNo() {
        ArrayList<Account> list = read();
        int max = 1000;
        for (Account a : list) if (a.accNo > max) max = a.accNo;
        return max + 1;
    }
}