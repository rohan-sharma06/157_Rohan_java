class Emp {
    String name;
    int id;
    String org;

    Emp(String name, int id, String org) {
        this.name = name;
        this.id = id;
        this.org = org;
    }

    void EmpDetails() {
        System.out.println(id + " " + org + " " + name);
    }
}

class Faculty extends Emp {
    String dept;
    String subj;

    Faculty(String name, int id, String org, String dept, String subj) {
        super(name, id, org); // parent constructor call
        this.dept = dept;
        this.subj = subj;
    }

    void facultyDetails() {
        System.out.println(dept + " " + subj);
    }
}

public class inheritance_single {
    public static void main(String[] args) {
        Faculty f = new Faculty("Yash", 908, "KIET", "AIML", "ML");

        f.EmpDetails();
        f.facultyDetails();
    }
}
