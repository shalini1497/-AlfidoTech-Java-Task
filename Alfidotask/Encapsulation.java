
class EncapsulationStudent {

    private String name;

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    // Getter
    public String getName() {
        return name;
    }
}

public class Encapsulation {

    public static void main(String[] args) {

        EncapsulationStudent s = new EncapsulationStudent();

        s.setName("Priya");

        System.out.println("Student Name: " + s.getName());
    }
}

