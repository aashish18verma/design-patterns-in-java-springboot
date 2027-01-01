package creational.prototype;

public class Employee{
    private String name;
    private int age;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    //implement the copy method to create a new Employee object with the same properties as the given employee
    Employee copy(Employee employee) {
        return new Employee(employee.getName(), employee.getAge());
    }

}
