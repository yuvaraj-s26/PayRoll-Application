package JavaAssign;

public class PayrollService {
    public double computePay(Employee emp, Timesheet sheet) {
        return emp.computePay(sheet.getTotalHours(), sheet.getHolidayHours());
    }

    public void generateSlip(Employee emp, Timesheet sheet, double pay) {
        System.out.println("\n---- Payslip ----");
        System.out.println("Employee: " + emp.getName());
        System.out.println("Role: " + emp.getRole());
        System.out.println("Hours Worked: " + sheet.getTotalHours());
        System.out.println("Holiday Hours: " + sheet.getHolidayHours());
        System.out.println("Total Pay: $" + pay);
        System.out.println("Bank: " + emp.getBankAccount());
        System.out.println("-----------------");
    }

    public void projectReport(Project project, Timesheet sheet) {
        System.out.println("Project: " + project.getName() +
                " | Client: " + project.getClient() +
                " | Total Hours: " + sheet.getTotalHours());
    }
}

