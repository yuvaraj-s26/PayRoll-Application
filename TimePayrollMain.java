package JavaAssign;
import java.util.*;
public class TimePayrollMain {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        List<Employee> employees = new ArrayList<>();
	        List<Manager> managers = new ArrayList<>();
	        List<Project> projects = new ArrayList<>();
	        List<Timesheet> timesheets = new ArrayList<>();
	        PayrollService payroll = new PayrollService();
	        int empCounter = 1, mgrCounter = 100, projCounter = 1, sheetCounter = 1;

	        while (true) {
	            System.out.println("\n--- Timesheet & Payroll Menu ---");
	            System.out.println("1. Add Employee");
	            System.out.println("2. Add Manager");
	            System.out.println("3. Add Project");
	            System.out.println("4. Log Hours");
	            System.out.println("5. Submit & Approve Timesheet");
	            System.out.println("6. Compute Payroll");
	            System.out.println("7. Project Report");
	            System.out.println("8. Exit");
	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();
	            sc.nextLine();

	            switch (choice) {
	                case 1:
	                    System.out.print("Name: ");
	                    String eName = sc.nextLine();
	                    employees.add(new Employee(empCounter++, eName, "Employee", 20, "BANK123"));
	                    System.out.println("Employee added!");
	                    break;
	                case 2:
	                    System.out.print("Name: ");
	                    String mName = sc.nextLine();
	                    managers.add(new Manager(mgrCounter++, mName, "Manager", 30, "BANK456"));
	                    System.out.println("Manager added!");
	                    break;
	                case 3:
	                    System.out.print("Project Name: ");
	                    String pName = sc.nextLine();
	                    System.out.print("Client: ");
	                    String client = sc.nextLine();
	                    projects.add(new Project(projCounter++, pName, client, 50));
	                    System.out.println("Project added!");
	                    break;
	                case 4:
	                    if (employees.isEmpty()) {
	                        System.out.println("Add employees first!");
	                        break;
	                    }
	                    System.out.print("Enter Employee ID: ");
	                    int eId = sc.nextInt();
	                    sc.nextLine();
	                    Timesheet ts = new Timesheet(sheetCounter++, eId, "2025-09-01");
	                    System.out.print("Days Worked: ");
	                    int days = sc.nextInt();
	                    sc.nextLine();
	                    for (int i = 0; i < days; i++) {
	                        System.out.print("Date (YYYY-MM-DD): ");
	                        String date = sc.nextLine();
	                        System.out.print("Hours: ");
	                        double hrs = sc.nextDouble();
	                        sc.nextLine();
	                        ts.logHours(date, hrs);
	                    }
	                    timesheets.add(ts);
	                    System.out.println("Hours logged!");
	                    break;
	                case 5:
	                    if (managers.isEmpty() || timesheets.isEmpty()) {
	                        System.out.println("Add managers/timesheets first!");
	                        break;
	                    }
	                    Manager mgr = managers.get(0);
	                    for (Timesheet t : timesheets) {
	                        t.setState("SUBMITTED");
	                        mgr.approveTimesheet(t);
	                    }
	                    break;
	                case 6:
	                    if (timesheets.isEmpty()) {
	                        System.out.println("No timesheets available!");
	                        break;
	                    }
	                    for (Timesheet t : timesheets) {
	                        if (!t.getState().equals("APPROVED")) {
	                            System.out.println("Timesheet " + t.getSheetId() + " not approved yet!");
	                            continue;
	                        }
	                        for (Employee emp : employees) {
	                            if (emp.getEmpId() == t.getEmpId()) {
	                                double pay = payroll.computePay(emp, t);
	                                payroll.generateSlip(emp, t, pay);
	                            }
	                        }
	                        for (Manager m : managers) {
	                            double pay = payroll.computePay(m, t);
	                            payroll.generateSlip(m, t, pay);
	                        }
	                    }
	                    break;
	                case 7:
	                    if (projects.isEmpty() || timesheets.isEmpty()) {
	                        System.out.println("Add projects/timesheets first!");
	                        break;
	                    }
	                    for (Project p : projects) {
	                        payroll.projectReport(p, timesheets);
	                    }
	                    break;
	                case 8:
	                    System.out.println("Exiting...");
	                    return;
	                default:
	                    System.out.println("Invalid choice!");
	            }
	       }
   }
}