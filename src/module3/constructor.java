package module3;

public class constructor {
    String name;

    constructor(String n) {
        name = n;
    }

    void display() {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        constructor p = new constructor("Pavithra");
        p.display();
    }
}
