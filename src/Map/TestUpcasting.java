package Map;

public class TestUpcasting {
    public static void main(String[] args) {
        // Child object with child reference
        Child c = new Child();
        c.parentMethod();    // Parent method
        c.childMethod();     // Child method
        c.commonMethod();    // Child overridden commonMethod

        System.out.println("--- Upcasting ---");
        // Child object with parent reference (upcasting)
        Parent p = new Child(); // Upcasting
        p.parentMethod();       // Parent method
        p.commonMethod();       // Child overridden commonMethod
        // p.childMethod();     // ERROR! Not accessible
    }
}
