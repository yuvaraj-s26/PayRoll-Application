
package JavaAssign;
public class Employee {
    protected int empId;
    protected String name;
    protected String role;
    protected double hourlyRate;
    protected String bankAccount;

    public Employee(int empId, String name, String role, double hourlyRate, String bankAccount) {
        this.empId = empId;
        this.name = name;
        this.role = role;
        this.hourlyRate = hourlyRate;
        this.bankAccount = bankAccount;
    }

    public int getEmpId() { return empId; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public double getHourlyRate() { return hourlyRate; }
    public String getBankAccount() { return bankAccount; }

    public double computePay(double hoursWorked, double holidayHours) {
        double regularHours = Math.min(40, hoursWorked);
        double overtimeHours = Math.max(0, hoursWorked - 40);
        return (regularHours * hourlyRate) +
               (overtimeHours * hourlyRate * 1.5) +
               (holidayHours * hourlyRate * 2);
    }
}
