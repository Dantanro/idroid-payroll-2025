package A2;

public class EmploymentInsurance extends Deductions
{
	public double calculateTax(double annualGrossSalary)
	{
		if(annualGrossSalary >= 65700) return 1077.48;
		else
		{
			return (annualGrossSalary/100)*1.64;
		}
	}
}
