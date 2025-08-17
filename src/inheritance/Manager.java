package inheritance;

public class Manager extends Employee {
    String department;

    public Manager(String name, int age, double salary, String department){
        super(name,age,salary);
        this.department = department;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
    }
}
