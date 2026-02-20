public class Employee {

    private int id;
    private String name;
    private Department department;
    private EmploymentType type;
    private double salary;

    private static int totalEmployee = 0;

    public Employee(int id, String name, Department department,
                    EmploymentType type, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.type = type;
        this.salary = salary;
        totalEmployee++;
    }

    public static int getTotalEmployee() {
        return totalEmployee;
    }
}