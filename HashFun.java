import java.util.*;  

public class HashFun {  
    public static void main(String[] args) {  
        // Creating HashMap  
        HashMap<Integer, String> a1 = new HashMap<>();  

        // Adding the values  
        a1.put(1, "Aman");  
        a1.put(2, "Ashu");  
        a1.put(3, "Shreya");  
        a1.put(4, "Shruti");  
        a1.put(5, "Shreyo");  

        // Adding duplicate keys / null values  
        a1.put(3, null);       // key=3 ka purana value replace hoke null ho jayega  
        a1.put(4, null);       // key=4 ka purana value replace hoke null ho jayega  
        a1.put(null, "ROHAN"); // null key bhi allowed hai ek baar  

        // Printing the values  
        System.out.println("HashMap elements: " + a1);  

        // Accessing methods  
        System.out.println("Get key 2: " + a1.get(2));  
        System.out.println("KeySet: " + a1.keySet());  
        System.out.println("Values: " + a1.values());  
        System.out.println("EntrySet: " + a1.entrySet());  
    }  
}