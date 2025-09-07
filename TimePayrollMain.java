package JavaAssign;
import java.util.Scanner;

public class TimePayrollMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create Employees
        System.out.print("Enter employee name: ");
        String empName = sc.nextLine();
        Employee emp = new Employee(101, empName, "Developer", 20, "BANK123");

        System.out.print("Enter manager name: ");
        String mgrName = sc.nextLine();
        Manager mgr = new Manager(102, mgrName, "Manager", 30, "BANK456");

        // Create Project
        Project project = new Project(1, "Website Revamp", "ABC Corp", 50);

        // Create Timesheet
        Timesheet ts = new Timesheet(1, emp.getEmpId(), "2025-09-01");

        // Log hours
        System.out.print("Enter number of days worked: ");
        int days = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < days; i++) {
            System.out.print("Enter date (YYYY-MM-DD): ");
            String date = sc.nextLine();
            System.out.print("Enter hours worked: ");
            double hrs = sc.nextDouble();
            sc.nextLine();
            ts.logHours(date, hrs);
        }

        // Holiday hours
        System.out.print("Any holiday hours? (yes/no): ");
        String holidayInput = sc.nextLine();
        if (holidayInput.equalsIgnoreCase("yes")) {
            System.out.print("Enter holiday date: ");
            String hDate = sc.nextLine();
            System.out.print("Enter holiday hours: ");
            double hHrs = sc.nextDouble();
            ts.logHolidayHours(hDate, hHrs);
        }

        // Submit & approve
        ts.setState("SUBMITTED");
        mgr.approveTimesheet(ts);

        // Payroll
        PayrollService payroll = new PayrollService();
        double pay = payroll.computePay(emp, ts);
        payroll.generateSlip(emp, ts, pay);

        double mgrPay = payroll.computePay(mgr, ts);
        payroll.generateSlip(mgr, ts, mgrPay);

        // Project Report
        payroll.projectReport(project, ts);
    }
}
