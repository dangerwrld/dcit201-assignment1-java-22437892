// Patrick Tetteh - 22437892 - Question 3
public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, int hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        int overtime = hoursWorked - 160;
        return 160 * hourlyRate + overtime * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}