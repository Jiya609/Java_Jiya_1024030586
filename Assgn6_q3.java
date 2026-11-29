import java.io.*;

class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    int employeeID;
    String name;
    String department;
    double salary;

    Employee(int employeeID, String name,
            String department, double salary) {
        this.employeeID = employeeID;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("-------------------------");
    }
}

public class EmployeeSerialization {

    public static void main(String[] args) {

        // Serialization
        try (ObjectOutputStream oos =
                new ObjectOutputStream(
                        new FileOutputStream("employees.dat"))) {

            Employee e1 = new Employee(
                    101, "Aman", "IT", 45000);

            Employee e2 = new Employee(
                    102, "Priya", "HR", 50000);

            Employee e3 = new Employee(
                    103, "Rahul", "Finance", 55000);

            oos.writeObject(e1);
            oos.writeObject(e2);
            oos.writeObject(e3);

            System.out.println("Employees serialized successfully.");

        } catch (IOException e) {
            System.out.println("Serialization error: "
                    + e.getMessage());
        }

        // Deserialization
        try (ObjectInputStream ois =
                new ObjectInputStream(
                        new FileInputStream("employees.dat"))) {

            System.out.println("\nEmployee Records:");

            while (true) {
                Employee e = (Employee) ois.readObject();
                e.display();
            }

        } catch (EOFException e) {
            System.out.println("All employee records retrieved.");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization error: "
                    + e.getMessage());
        }
    }
}
