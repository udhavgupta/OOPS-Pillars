package StreamApi;

public class Employee {
    private String name;
    private String Role;
    private int salary;

    public int getSalary() {
        return salary;
    }

    public Employee(String name, String role, int salary) {
        this.name = name;
        Role = role;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", Role='" + Role + '\'' +
                ", salary=" + salary +
                '}';
    }
}

