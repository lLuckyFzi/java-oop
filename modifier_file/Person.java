package modifier_file;

public class Person {
    protected String name;

    public void setName(String name) {
        this.name = name;
        System.out.println("Attribute name is changed to '" + this.name + "'");
    }
    
    public String getName() {
        return this.name;
    }
}