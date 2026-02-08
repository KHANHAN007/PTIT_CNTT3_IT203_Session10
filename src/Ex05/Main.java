package Ex05;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[3];

        employees[0] = new OfficeStaff("Nguyen Van A", 8000000);
        employees[1] = new Manager("Tran Thi B", 12000000, 3000000);
        employees[2] = new OfficeStaff("Le Van C", 9000000);

        double totalSalary = 0;

        for (Employee e : employees) {
            double salary = e.calculateSalary();
            System.out.println(e.getName() + " - Lương: " + salary);
            totalSalary += salary;
        }

        System.out.println("=> TỔNG LƯƠNG: " + totalSalary);
    }
}
