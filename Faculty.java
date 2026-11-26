
public class Faculty extends LibraryMember {

    private String department;
    private String designation;

    Faculty(int memberId, String memberName, String contactNumber,
            String department, String designation) {

        super(memberId, memberName, contactNumber);

        this.department = department;
        this.designation = designation;
    }

    @Override
    void displayMemberDetails() {

        System.out.println("\n----- FACULTY DETAILS -----");

        displayCommonDetails();

        System.out.println("Department: " + department);
        System.out.println("Designation: " + designation);
    }
}
