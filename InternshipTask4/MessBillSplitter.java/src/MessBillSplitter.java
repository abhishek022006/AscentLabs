import java.util.*;

public class MessBillSplitter {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static HashMap<String, Double> balances = new HashMap<>();

    // Add a member
    static void addMember(String name) {
        if (!balances.containsKey(name)) {
            balances.put(name, 0.0);
            System.out.println(name + " added successfully!");
        } else {
            System.out.println("Member already exists.");
        }
    }

    // Add an expense and split it equally
    static void addExpense(String paidBy, double amount,
                           String description) {

        if (!balances.containsKey(paidBy)) {
            System.out.println("Member does not exist.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }

        int members = balances.size();

        if (members == 0) {
            System.out.println("No members available.");
            return;
        }

        expenses.add(new Expense(paidBy, amount, description));

        double share = amount / members;

        // Person who paid gets credited
        balances.put(paidBy,
                balances.get(paidBy) + amount - share);

        // Everyone else owes their share
        for (String member : balances.keySet()) {
            if (!member.equals(paidBy)) {
                balances.put(member,
                        balances.get(member) - share);
            }
        }

        System.out.println("Expense added successfully!");
    }

    // Display all expenses
    static void showExpenses() {
        System.out.println("\n----- EXPENSE HISTORY -----");

        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        for (Expense e : expenses) {
            System.out.println(
                    "Paid by: " + e.paidBy +
                            " | Amount: Rs. " + e.amount +
                            " | For: " + e.description
            );
        }
    }

    // Display balances
    static void showBalances() {
        System.out.println("\n----- MEMBER BALANCES -----");

        for (String member : balances.keySet()) {
            double balance = balances.get(member);

            System.out.printf("%s : Rs. %.2f (%s)%n",
                    member,
                    Math.abs(balance),
                    balance >= 0 ? "Gets back" : "Owes");
        }
    }

    // Calculate who owes whom
    static void settleBalances() {

        System.out.println("\n----- SETTLEMENT SUMMARY -----");

        ArrayList<String> creditors = new ArrayList<>();
        ArrayList<String> debtors = new ArrayList<>();

        HashMap<String, Double> credit = new HashMap<>();
        HashMap<String, Double> debt = new HashMap<>();

        for (String member : balances.keySet()) {
            double balance = balances.get(member);

            if (balance > 0.001) {
                creditors.add(member);
                credit.put(member, balance);
            } else if (balance < -0.001) {
                debtors.add(member);
                debt.put(member, -balance);
            }
        }

        int i = 0, j = 0;

        while (i < debtors.size() && j < creditors.size()) {

            String debtor = debtors.get(i);
            String creditor = creditors.get(j);

            double amount = Math.min(
                    debt.get(debtor),
                    credit.get(creditor));

            System.out.printf("%s owes %s Rs. %.2f%n",
                    debtor, creditor, amount);

            debt.put(debtor, debt.get(debtor) - amount);
            credit.put(creditor, credit.get(creditor) - amount);

            if (debt.get(debtor) < 0.001) {
                i++;
            }

            if (credit.get(creditor) < 0.001) {
                j++;
            }
        }

        if (debtors.isEmpty() && creditors.isEmpty()) {
            System.out.println("All expenses are settled!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== MESS BILL SPLITTER =====");
            System.out.println("1. Add Member");
            System.out.println("2. Add Expense");
            System.out.println("3. Show Expenses");
            System.out.println("4. Show Balances");
            System.out.println("5. Who Owes Whom?");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter member name: ");
                    String name = sc.nextLine();
                    addMember(name);
                    break;

                case 2:
                    System.out.print("Who paid? ");
                    String payer = sc.nextLine();

                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter description: ");
                    String description = sc.nextLine();

                    addExpense(payer, amount, description);
                    break;

                case 3:
                    showExpenses();
                    break;

                case 4:
                    showBalances();
                    break;

                case 5:
                    settleBalances();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}