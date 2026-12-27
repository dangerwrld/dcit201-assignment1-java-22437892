// Patrick Tetteh - 22437892 - Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Serwaa", "E001", 4500.0),
            new HourlyEmployee("Kwame Boateng", "E002", 25.0, 170),
            new HourlyEmployee("Efua Asante", "E003", 25.0, 150),
            new CommissionEmployee("Yaw Darko", "E004", 2000.0, 30000.0, 0.05),
            new Intern("Abena Osei", "E005")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (10%%) for Ama: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%) for Ama: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
