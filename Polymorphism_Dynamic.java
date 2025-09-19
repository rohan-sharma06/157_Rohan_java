class EmployeePoly {
    private String Emp_name;

    // Setter for Emp_name
    public void setEmpName(String name) {
        this.Emp_name = name;
    }

    // Getter for Emp_name (optional)
    public String getEmpName() {
        return Emp_name;
    }

    void details() {
        System.out.println("Name: " + Emp_name);
    }

    void details(int salary, String institute) {
        System.out.println("Salary: " + salary + ", Institute name = " + institute);
    }

    void details(String institute) {
        System.out.println("Institute name: " + institute);
    }

    void details(String institute, int salary) {
        System.out.println(institute + " " + salary);
    }
}

class Faculty extends EmployeePoly {
    @Override
    void details() {
        super.details();
        System.out.println("Welcome faculties");
    }
}

public class Polymorphism_Dynamic {
    public static void main(String[] args) {
        Faculty x = new Faculty();
        x.setEmpName("Rohan Sharma");
        x.details();  // Calls overridden method in Faculty class
        
        // Extra examples to demonstrate method overloading
        x.details(50000, "ABC Institute");
        x.details("XYZ Institute");
        x.details("PQR Institute", 60000);
    }
}
