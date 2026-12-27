public class Volunteer extends Member {

    private String assignedTask;
    private int hoursWorked;

    public Volunteer(int age, String email, int memberId,
                     String name, String role, String assignedTask) {

        super(age, email, memberId, name, role);

        this.assignedTask = assignedTask;
        this.hoursWorked = 0;
    }

    public void completeTask() {
        System.out.println(
                getName() + " completed " + assignedTask
        );
    }

    public void updateHours(int hours) {

        if (hours <= 0) {
            System.out.println("Invalid working hours!");
            return;
        }

        hoursWorked += hours;
    }

    @Override
    public void performDuty() {
        System.out.println(
                getName() + " is performing: " + assignedTask
        );
    }

    @Override
    public void showPermissions() {
        System.out.println(
                "Permissions: Complete assigned tasks " +
                        "and update working hours."
        );
    }
}