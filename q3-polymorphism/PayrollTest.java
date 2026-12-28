
/*
 * Name: Mavis Akua Danquah
 * Student ID: 22475283
 * Question: 3 - Polymorphism
 */

public class PayrollTest {
    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 4000.00),
            new HourlyEmployee("Kojo Asare", "ST002", 20.00, 170),
            new CommissionEmployee("Abena Owusu", "ST003", 2500.00, 20000.00, 0.05),
            new Intern("Yaw Boateng", "ST004")
        };

        System.out.println("STAFF PAYROLL");
        System.out.println("-------------");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println();

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.println();

        System.out.printf("Ama's 10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("Ama's 15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println();

        System.out.println("EMPLOYEE DESCRIPTIONS");
        System.out.println("---------------------");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
