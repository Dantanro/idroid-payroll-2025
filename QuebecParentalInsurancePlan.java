package A2;

public class QuebecParentalInsurancePlan extends Deductions
{
	public double calculateTax(double annualGrossSalary)
	{
		if(annualGrossSalary >= 98000) return 484.12;
		else
		{
			return (annualGrossSalary/100)*0.494;
		}
	}
}