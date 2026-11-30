package Pet;

public class Pet {
    // Private variables for the pet's information.
    private String name;
    private String type;
    private int age;
    // Default constructor.
    public Pet() {
        setName("Pet Name");
        setType("Animal");
        setAge(1);
    }
    // Custom constructor.
    public Pet(String newName, String newType, int newAge) {
        setName(newName);
        setType(newType);
        setAge(newAge);
    }
    public String getName() {
        return name;
    }
    public void setName(String newName) {
        name = newName;
    }
    public String getType() {
        return type;
    }
    public void setType(String newType) {
        type = newType;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int newAge) {
        age = newAge;
    }
    // Returns the sound the animal makes.
    public String speak() {
        if (type.equalsIgnoreCase("dog")) {
            return "Woof";
        } else if (type.equalsIgnoreCase("cat")) {
            return "Meow";
        } else {
            return "Yowl";
        }
    }
    // Puts the pet's information into a string.
    public String toString() {
        String info = "Pet information:";
        info += "\nType: " + getType();
        info += "\nName: " + getName();
        info += "\nSound: " + speak();
        info += "\nAge:  " + getAge();
        return info;
    }
}
