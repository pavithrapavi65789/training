package module3;

public class Studentclass {
    String name;
    int marks;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        Studentclass s = new Studentclass();
        s.name = "Pavithra";
        s.marks = 85;
        s.display();
    }

}
