package task2;

public class Person {
    // різні типи полів
    private String name = "Ivan";
    private int age = 20;
    private double salary = 1500.50;
    public boolean isStudent = true;

    public Person() {}

    public void sayHello() {
        System.out.println("Hello, I am " + name);
    }

    // метод без параметрів
    public String getInfo() {
        return "Name: " + name + ", Age: " + age + ", Salary: " + salary;
    }

    // метод с параметром
    public void setSalary(double newSalary) {
        this.salary = newSalary;
        System.out.println("Salary updated to: " + salary);
    }

    // не повинен виводитись
    private void secretMethod() {
        System.out.println("This is a secret method!");
    }
}