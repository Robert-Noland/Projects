public class Pet {
    // Private data that stores the pet's name.
    private String name;

    // Default constructor sets the starting name.
    public Pet() {
        setName("Pet Name");
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        name = newName;
    }

    // Returns the pet's information as a String.
    public String toString() {
        return "Pet information:\nName: " + getName();
    }

    public static void main(String[] args) {
        // Create the first pet using the default constructor.
        Pet p1 = new Pet();
        System.out.println(p1.toString());
        System.out.println();

        // Create a second pet and change its name using the set method.
        Pet p2 = new Pet();
        p2.setName("Buster");
        System.out.println(p2.toString());
    }
}
