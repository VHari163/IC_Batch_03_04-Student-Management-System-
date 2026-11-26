
public class Student extends LibraryMember {

    private String department;
    private int year;

    Student(int memberId, String memberName, String contactNumber,
            String department, int year) {

        super(memberId, memberName, contactNumber);

        this.department = department;
        this.year = year;
    }

    @Override
    void displayMemberDetails() {

        System.out.println("\n----- STUDENT DETAILS -----");

        displayCommonDetails();

        System.out.println("Department: " + department);
        System.out.println("Year: " + year);
    }
}
