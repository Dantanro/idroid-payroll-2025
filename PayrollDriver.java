//---------------------------------------------------------
//Assignment 2
//Question: 1
//Written by: (Nicolas Sorescu 40312759)
//---------------------------------------------------------

package A2;

import java.util.InputMismatchException;
import java.util.Scanner;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.IOException;

public class PayrollDriver 
{
	static Employee[] employeeArray = new Employee[0];
	static int linesRead = 0;
	static int errorWritten = 0;
	static Scanner inputStream = null;
	static PrintWriter outputErrorStream = null;
	static Scanner lineReaderScanner = null;
	
	public static void main(String[] args) 
	{
		try
		{
			employeeArray = new Employee[0];
			readFile("C:\\Users\\Elypatraulea\\eclipse-workspace\\A2\\payroll.txt");
			writeFile();
		}
		catch(FileNotFoundException e)
		{
			System.out.println(e.getMessage());
		}
		finally
		{
			inputStream.close();
			lineReaderScanner.close();
			outputErrorStream.close();
			System.out.println("> Opening file payroll");
			System.out.println("> Reading file payroll");
			System.out.println("> " + linesRead + " lines read from file");
			System.out.println("> " + errorWritten + " lines written to error file");
			System.out.println("> Writing report file");
		}
	}
	
	public static void readFile(String textFile) throws FileNotFoundException
	{
		long employeeNumber;
		String firstName;
		String lastName;
		double hoursWorked;
		double hourlyWage;
		
		Employee employeeToAdd = new Employee();
		
		inputStream = new Scanner(new FileInputStream(textFile));
		outputErrorStream = new PrintWriter(new FileOutputStream("payrollError.txt", true));
		
		while(inputStream.hasNextLine())
		{
			String fullLineRead = "";
			try
			{
				linesRead++;
				Employee[] employeeArrayNew;
				
				employeeArrayNew = new Employee[employeeArray.length + 1];
				for(int i = 0; i < employeeArray.length; i++)
				{
					employeeArrayNew[i] = employeeArray[i];
				}
				
				fullLineRead = inputStream.nextLine();;
				lineReaderScanner = new Scanner(fullLineRead);
				
				employeeNumber = lineReaderScanner.nextLong();
				firstName = lineReaderScanner.next();
				lastName = lineReaderScanner.next();
				hoursWorked = lineReaderScanner.nextDouble();
				hourlyWage = lineReaderScanner.nextDouble();

				employeeToAdd = new Employee(employeeNumber, firstName, lastName, hoursWorked, hourlyWage);
				if(hourlyWage <= 15.75) throw new MinimumWageException(employeeToAdd.toString() + "Minimum Wage is to low");
				employeeArrayNew[employeeArray.length] = employeeToAdd;
				employeeArray = employeeArrayNew;
			}
			catch(InputMismatchException e)
			{
				errorWritten++;
				outputErrorStream.println(fullLineRead);
			}
			catch(MinimumWageException e)
			{
				errorWritten++;
				outputErrorStream.println(fullLineRead);
			}
			catch(Exception e)
			{
				errorWritten++;
				outputErrorStream.println(fullLineRead);
			}
		}
	}	


	public static void writeFile()
	{
		PrintWriter outputStream = null;
		
		try
		{
			outputStream = new PrintWriter(new FileOutputStream("payrollReport.txt", true));
			
			outputStream.println("                                         iDroid Solutions                                              ");
			outputStream.println("                                      ---------------------                                            ");
			outputStream.println("Employee       First name       Last Name       Gross salary       Deductions       Net salary         ");
			outputStream.println("Number                                                                                                 ");
			outputStream.println("-------------------------------------------------------------------------------------------------------");
			
			for(int i = 0; i < employeeArray.length; i++)
			{
				ProvincialIncomeTax provincialDeductions = new ProvincialIncomeTax();
				FederalIncomeTax federalDeductions = new FederalIncomeTax();
				QuebecPensionPlan quebecPensionPlanDeductions = new QuebecPensionPlan();
				EmploymentInsurance employmentInsuranceDeductions = new EmploymentInsurance();
				QuebecParentalInsurancePlan quebecParentalInsurancePlanDeductions = new QuebecParentalInsurancePlan();
				
				
				double AnnualGrossSalary = employeeArray[i].getAnnualGrossSalary();
				double deductions;

				deductions = provincialDeductions.calculateTax(AnnualGrossSalary);
				deductions = deductions + federalDeductions.calculateTax(AnnualGrossSalary);
				deductions = deductions + quebecPensionPlanDeductions.calculateTax(AnnualGrossSalary);
				deductions = deductions + employmentInsuranceDeductions.calculateTax(AnnualGrossSalary);
				deductions = deductions + quebecParentalInsurancePlanDeductions.calculateTax(AnnualGrossSalary);
				deductions = (Math.floor(deductions * 100) / 100);
				
				double netSalary;
				netSalary = AnnualGrossSalary - deductions;
				
				outputStream.printf(employeeArray[i].toString() + "$" + String.format("%.2f", deductions) + "          " + "$" + String.format("%.2f", netSalary));
				outputStream.println();
			}
		}
		catch(FileNotFoundException e)
		{
			System.out.println(e.getMessage());
		}
		finally
		{
			outputStream.close();
		}
	}
	
}
		
		
		
		
		
		
		