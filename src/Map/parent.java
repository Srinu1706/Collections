package Map;
class Parent {
    void parentMethod() {
        System.out.println("Parent method");
    }

    void commonMethod() {
        System.out.println("Parent commonMethod");
    }
}

class Child extends Parent {
    void childMethod() {
        System.out.println("Child method");
    }

    @Override
    void commonMethod() {
        System.out.println("Child overridden commonMethod");
    }
}


