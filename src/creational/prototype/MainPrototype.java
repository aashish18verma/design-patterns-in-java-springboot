package creational.prototype;

public class MainPrototype {
    public static void main(String[] args) {
        Employee originalEmployee = new Employee("John Doe", 30);
        Employee copiedEmployee = originalEmployee.copy(originalEmployee);

        System.out.println("Original Employee: " + originalEmployee);
        System.out.println("Copied Employee: " + copiedEmployee);
    }
}
