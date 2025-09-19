import java.util.*;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> employees = new LinkedList<>();

        employees.add("John");                       // Add at the end
        employees.add(1, "Raj");                     // Add "Raj" at index 1
        employees.addFirst("Sophia");               // Add "Sophia" at the beginning
        employees.addLast("Arjun");                 // Add "Arjun" at the end

        System.out.println("Employees after adding: " + employees);

        System.out.println("GetFirst: " + employees.getFirst());
        System.out.println("GetLast: " + employees.getLast());
        System.out.println("Get index 2: " + employees.get(2));
    }
}
