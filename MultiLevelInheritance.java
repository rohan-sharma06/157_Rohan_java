class Employee {
    String name;
    int id;
    String org;

    void printEmployeeDetails() {
        System.out.println("Employee Details: " + name + ", " + id + ", " + org);
    }
}

class Faculty extends Employee {
    String department;
    String subject;

    void printFacultyDetails() {
        System.out.println("Faculty Details: " + department + ", " + subject);
    }
}

class Staff extends Faculty {
    String shift;

    void printStaffDetails() {
        System.out.println("Staff Details: Shift - " + shift);
    }
}

public class MultiLevelInheritance {
    public static void main(String[] args) {
        Staff staffMember = new Staff();

        staffMember.id = 101;
        staffMember.name = "Yash Varshney";
        staffMember.org = "KIET";
        staffMember.department = "CSEAIML";
        staffMember.subject = "JAVA";
        staffMember.shift = "A";

        staffMember.printEmployeeDetails();
        staffMember.printFacultyDetails();
        staffMember.printStaffDetails();
    }
}
