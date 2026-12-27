public class President extends Member {

    private int termDuration;
    private String department;

    public President(int age, String email, int memberId,
                     String name, String role, String department) {

        super(age, email, memberId, name, role);

        this.termDuration = 2;
        this.department = department;
    }

    public String approveEvent(String event) {
        return event + " is approved.";
    }

    public String conductMeetings() {
        return "Meeting has been scheduled.";
    }

    public String assignTask() {
        return "Task assigned to club member.";
    }

    @Override
    public void performDuty() {
        System.out.println("Managing club operations.");
    }

    @Override
    public void showPermissions() {
        System.out.println(
                "Permissions: Approve events, assign tasks " +
                        "and supervise club activities."
        );
    }
}