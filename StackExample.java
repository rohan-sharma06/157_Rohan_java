import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();

        for (int i = 1; i <= 7; i++) {
            st.push(i);
        }

        System.out.println("Stack: " + st);
        System.out.println("Peek: " + st.peek());

        System.out.println("Pop: " + st.pop());
        System.out.println("Stack after pop: " + st);

        int pos = st.search(5);
        System.out.println("Position of 5 from top: " + pos);

        System.out.println("Is stack empty? " + st.isEmpty());
    }
}
