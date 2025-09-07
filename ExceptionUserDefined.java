class InvalidEmployeeId extends Exception{
    InvalidEmployeeId(String message){
        super(message);
    }
}


class Emp_loyee{
    int empId;
    String name;

    Emp_loyee(int empId, String name) throws InvalidEmployeeId{
        if(empId <= 0){
            throw new InvalidEmployeeId("Emp_loyee id must be +ve");
        }
        this.empId = empId;
        this.name = name;
        System.out.println("Emp_loyee created = "+empId+" "+name);
    }
}


public class ExceptionUserDefined {
    public static void main(String[] args) {
        try{
            Emp_loyee e1 = new Emp_loyee(101, "Alice");

            Emp_loyee e2 = new Emp_loyee(-5, "bob");
        } catch(InvalidEmployeeId e){
            System.out.println("Exception "+e.getMessage());
        }
    }
}
