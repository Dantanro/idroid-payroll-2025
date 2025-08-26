//---------------------------------------------------------
//Assignment 2
//Question: 1
//Written by: (Nicolas Sorescu 40312759)
//---------------------------------------------------------
package A2;
public class Employee 
{
	public long employeeNumber;
	public String firstName;
	public String lastName;
	public double hoursWorked;
	public double hourlyWage; 
	public double annualGrossSalary;
	

	public Employee()
	{
		this.employeeNumber = 0;
		this.firstName = "";
		this.lastName = "";
		this.hoursWorked = 0;
		this.hourlyWage = 0;
		this.annualGrossSalary = 0;
	}
	
	public Employee(long employeeNumber, String firstName, String lastName, double hoursWorked, double hourlyWage)
	{
		this.employeeNumber = employeeNumber;
		this.firstName = firstName;
		this.lastName = lastName;
		this.hoursWorked = hoursWorked;
		this.hourlyWage = hourlyWage;
		this.annualGrossSalary = hoursWorked * hourlyWage * 52;
	}
	
	public Employee(Employee employee)
	{
		this.employeeNumber = employee.employeeNumber;
		this.firstName = employee.firstName;
		this.lastName = employee.lastName;
		this.hoursWorked = employee.hoursWorked;
		this.annualGrossSalary = employee.annualGrossSalary;
	}
	
	public long getEmployeeNumber()
	{
		return this.employeeNumber;
	}
	
	public String getFirstName()
	{
		return this.firstName;
	}
	
	public String getLastName()
	{
		return this.lastName;
	}
	
	public double getHoursWorked()
	{
		return this.hoursWorked;
	}
	
	public double getHourlyWage()
	{
		return this.hourlyWage;
	}
	
	public double getAnnualGrossSalary()
	{
		return this.annualGrossSalary;
	}
	
	//sets
	
	public void setEmployeeNumber(long employeeNumber)
	{
		this.employeeNumber = employeeNumber;
	}
	
	public void setFirstName(String firstName)
	{
		this.firstName = firstName;
	}
	
	public void setLastName(String lastName)
	{
		this.lastName = lastName;
	}
	
	public void setHoursWorked(double hoursWorked)
	{
		this.hoursWorked = hoursWorked;
	}
	
	public void setHourlyWage(double hourlyWage)
	{
		this.hourlyWage = hourlyWage;
	}
	
	public void setAnnualGrossSalary(double annualGrossSalary)
	{
		this.annualGrossSalary = annualGrossSalary;
	}
	
	
	public String toString()
	{
		String line = employeeNumber + "          " + firstName + "          " + lastName + "         $" + String.format("%.2f", annualGrossSalary) + "            ";
		return line;
	}
	
	public boolean equals(Object o)
	{
		if(o == null) return false;
		else if(o.getClass() != this.getClass()) return false;
		else
		{
			Employee employee = (Employee) o;
			return (this.employeeNumber == employee.employeeNumber && 
					this.firstName == employee.firstName && 
					this.lastName == employee.lastName && 
					this.hoursWorked == employee.hoursWorked && 
					this.hourlyWage == employee.hourlyWage &&
					this.annualGrossSalary == employee.annualGrossSalary);
		}
	}
}
