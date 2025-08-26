package A2;

public class QuebecPensionPlan extends Deductions
{
	public double calculateTax(double annualGrossSalary)
	{
		if(annualGrossSalary >= 71300) return 7700.40;
		else
		{
			return (annualGrossSalary/100)*10.8;
		}
	}
}
