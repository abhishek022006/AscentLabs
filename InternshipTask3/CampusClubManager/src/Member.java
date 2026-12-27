public class Member {

    private int memberId;
    private String name;
    private int age;
    private String email;
    private String role;

    public Member(int age, String email, int memberId,
                  String name, String role) {

        this.age = age;
        this.email = email;
        this.memberId = memberId;
        this.name = name;
        this.role = role;
    }

    public void performDuty() {
        System.out.println("Performing general club duties.");
    }

    public void displayDetails() {

        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
        System.out.println("Role: " + role);
    }

    public void showPermissions() {
        System.out.println("Basic member permissions.");
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}