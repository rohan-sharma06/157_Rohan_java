public class ExceptionExample {
    public static void main(String[] args) {
        System.out.println(1);
        System.out.println(2);
        System.out.println(3);


        try {
        System.out.println(100/0); // Arithmetic Exception
        System.out.println("Hello from try block");

        } catch (Exception e) {
            System.out.println(e);
        }


        System.out.println(4);
        System.out.println(5);
    }
}
