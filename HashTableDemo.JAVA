import java.util.Hashtable;

public class HashTableDemo {
    public static void main(String[] args) {
        Hashtable<Integer,String> table = new Hashtable<>();

        table.put(1, "ABC");
        table.put(4, "xyz");

        //table.put(3,null);

        System.out.println("our hashtabke is: "+ table);

        //table.put(4,Laxmi);

        System.out.println(table.putIfAbsent(4, "laxmi"));


    }
}