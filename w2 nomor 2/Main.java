public class Main {

    public static void main(String[] args) {

        Department d = new Department("IT");
        EmploymentType t = new EmploymentType("Full Time");

        Employee e1 = new Employee(1, "Budi", d, t, 5000000);
        Employee e2 = new Employee(2, "Siti", d, t, 6000000);

        System.out.println("Total Employee: " + Employee.getTotalEmployee());
    }
}