package A2;

public class ProvincialIncomeTax extends Deductions
{
	public double calculateTax(double annualGrossSalary)
	{
		double tax = 0;
		
		if(annualGrossSalary < 18571)
		{
			return tax;
		}
		else if(annualGrossSalary < 53255)
		{
			tax = (annualGrossSalary - 18571) * 0.14;
			return tax;
		}
		else if(annualGrossSalary < 106495)
		{
			tax = (53255 - 18571) * 0.14;
			tax = tax + ((annualGrossSalary - 53255) * 0.19);
			return tax;
		}
		else if(annualGrossSalary < 129590)
		{
			tax = (53255 - 18571) * 0.14;
			tax = tax + (106495 - 53255) * 0.19;
			tax = tax + ((annualGrossSalary - 106495) * 0.24);
			return tax;
		}
		else if(annualGrossSalary > 129590)
		{
			tax = (53255 - 18571) * 0.14;
			tax = tax + (106495 - 53255) * 0.19;
			tax = tax + (129590 - 106495) * 0.24;
			tax = tax + ((annualGrossSalary - 129590) * 0.2575);
			return tax;
		}
		else return tax;
	}
}
