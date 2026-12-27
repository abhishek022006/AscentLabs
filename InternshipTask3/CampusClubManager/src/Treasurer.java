import java.util.ArrayList;

public class Treasurer extends Member {

    private int initialAmount;
    private int budget;
    private int totalIncome;
    private int totalExpense;

    private ArrayList<String> transactions = new ArrayList<>();

    public Treasurer(int age, String email, int memberId,
                     String name, String role, int budget) {

        super(age, email, memberId, name, role);

        this.initialAmount = budget;
        this.budget = budget;
        this.totalIncome = 0;
        this.totalExpense = 0;
    }

    // Add money to the club account
    public void addMoney(int sum) {

        if (sum <= 0) {
            System.out.println("Invalid income amount!");
            return;
        }

        totalIncome += sum;
        budget += sum;

        transactions.add("Income: Rs. " + sum);

        System.out.println("Money added successfully.");
    }

    // Record money spent by the club
    public void recordExpense(int expenseAmount) {

        if (expenseAmount <= 0) {
            System.out.println("Invalid expense amount!");
            return;
        }

        if (expenseAmount > budget) {
            System.out.println("Insufficient funds!");
            return;
        }

        budget -= expenseAmount;
        totalExpense += expenseAmount;

        transactions.add("Expense: Rs. " + expenseAmount);

        System.out.println("Expense recorded successfully.");
    }

    // Display current balance
    public int displayBalance() {
        return budget;
    }

    // Generate financial report
    public void generateFinancialReport() {

        System.out.println("\n===== FINANCIAL REPORT =====");

        System.out.println("Treasurer: " + getName());
        System.out.println("Initial Budget: Rs. " + initialAmount);
        System.out.println("Total Income: Rs. " + totalIncome);
        System.out.println("Total Expenses: Rs. " + totalExpense);
        System.out.println("Available Balance: Rs. " + budget);

        System.out.println("\nTransaction History:");

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }

    @Override
    public void performDuty() {
        System.out.println(
                getName() + " is managing club finances."
        );
    }

    @Override
    public void showPermissions() {
        System.out.println(
                "Permissions: Add income, record expenses, " +
                        "view balance and generate financial reports."
        );
    }
}