package inheritance;

public class Employee {
    String name;
    int age;
    double salary;

    public Employee(String name, int age, double salary){
        this.age = age;
        this.name = name;
        this.salary = salary;
    }
    public void displayInfo() {
        System.out.println("Employee name: " + name + " age: " + age + " Salary: " + salary);
    }

    public static void main(String[] args) {
        Manager manager = new Manager("Hari",24,25000,"CSIT");
        Developer developer = new Developer("Diwash", 23, 35000, "Java");

        manager.displayInfo();
//        System.out.println("Developer Details: ");
        developer.displayInfo();
    }
}
