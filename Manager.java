package JavaAssign;

public class Manager extends Employee {
    public Manager(int empId, String name, String role, double hourlyRate, String bankAccount) {
        super(empId, name, role, hourlyRate, bankAccount);
    }

    @Override
    public double computePay(double hoursWorked, double holidayHours) {
        double basePay = super.computePay(hoursWorked, holidayHours);
        return basePay + 0.1 * basePay; // 10% bonus
    }

    public void approveTimesheet(Timesheet sheet) {
        sheet.setState("APPROVED");
        System.out.println("Timesheet " + sheet.getSheetId() + " approved by " + name);
    }
}
