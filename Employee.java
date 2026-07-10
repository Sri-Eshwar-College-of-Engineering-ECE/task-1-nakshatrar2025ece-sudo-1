 class Employee {

	    int employeeId;
	    String name;
	    double salary;

	    static int employeeCount = 0;
	    Employee(int id, String n, double s) {
	        employeeId = id;
	        name = n;
	        salary = s;
	        employeeCount++;
	    }
	    void displayEmployee() {
	        System.out.println("Employee ID: " + employeeId);
	        System.out.println("Name: " + name);
	        System.out.println("Salary: " + salary);
	        System.out.println();
	    }
	    static void displayEmployeeCount() {
	        System.out.println("Total Employees: " + employeeCount);
	    }
	    public static void main(String[] args) {

	        Employee e1 = new Employee(101, "Alice", 50000);
	        Employee e2 = new Employee(102, "Bob", 60000);
	        Employee e3 = new Employee(103, "Charlie", 55000);

	        e1.displayEmployee();
	        e2.displayEmployee();
	        e3.displayEmployee();

	        displayEmployeeCount();
	    }
}
