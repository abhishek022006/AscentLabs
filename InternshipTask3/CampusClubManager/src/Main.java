public class Main {

    public static void main(String[] args) {

        // Creating objects
        President p1 = new President(
                22, "rahul@gmail.com", 101,
                "Rahul Sharma", "President", "Management"
        );

        Treasurer t1 = new Treasurer(
                21, "priya@gmail.com", 102,
                "Priya Verma", "Treasurer", 50000
        );

        Volunteer v1 = new Volunteer(
                20, "aman@gmail.com", 103,
                "Aman Kumar", "Volunteer", "Registration"
        );

        Volunteer v2 = new Volunteer(
                19, "sneha@gmail.com", 104,
                "Sneha Singh", "Volunteer", "Decoration"
        );

        // Storing different objects in one array
        Member[] members = {p1, t1, v1, v2};

        // Displaying all members
        System.out.println("===== CLUB MEMBERS =====");

        for (Member m : members) {
            System.out.println("\n--------------------");
            m.displayDetails();
        }

        // Demonstrating polymorphism
        System.out.println("\n===== MEMBER DUTIES =====");

        for (Member m : members) {
            m.performDuty();
        }

        // Demonstrating permissions
        System.out.println("\n===== MEMBER PERMISSIONS =====");

        for (Member m : members) {
            System.out.println("\n" + m.getName());
            m.showPermissions();
        }

        // President operations
        System.out.println("\n===== PRESIDENT OPERATIONS =====");

        System.out.println(
                p1.approveEvent("Annual Fest")
        );

        System.out.println(p1.assignTask());

        // Treasurer operations
        System.out.println("\n===== TREASURER OPERATIONS =====");

        t1.addMoney(10000);
        t1.recordExpense(5000);

        System.out.println(
                "Available Balance: Rs. " + t1.displayBalance()
        );

        t1.generateFinancialReport();

        // Volunteer operations
        System.out.println("\n===== VOLUNTEER OPERATIONS =====");

        v1.completeTask();
        v1.updateHours(5);

        System.out.println("\n===== PROGRAM COMPLETED =====");
    }
}