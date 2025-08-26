package A2;

public class FederalIncomeTax extends Deductions
{
	public double calculateTax(double annualGrossSalary)
	{
		double tax = 0;
		
		if(annualGrossSalary < 16129)
		{
			return tax;
		}
		else if(annualGrossSalary < 57375)
		{
			tax = (annualGrossSalary - 16129) * 0.15;
			return tax;
		}
		else if(annualGrossSalary < 114750)
		{
			tax = (57375 - 16129) * 0.15;
			tax = tax + ((annualGrossSalary - 114750) * 0.205);
			return tax;
		}
		else if(annualGrossSalary < 177882)
		{
			tax = (57375 - 16129) * 0.15;
			tax = tax + (114750 - 57375) * 0.205;
			tax = tax + ((annualGrossSalary - 177882) * 0.26);
			return tax;
		}
		else if(annualGrossSalary < 253414)
		{
			tax = (57375 - 16129) * 0.15;
			tax = tax + (114750 - 57375) * 0.205;
			tax = tax + (177882 - 114750) * 0.26;
			tax = tax + ((annualGrossSalary - 253414) * 0.29);
			return tax;
		}
		else if(annualGrossSalary > 253414)
		{
			tax = (57375 - 16129) * 0.15;
			tax = tax + (114750 - 57375) * 0.205;
			tax = tax + (177882 - 114750) * 0.26;
			tax = tax + (253414 - 177882) * 0.29;
			tax = tax + ((annualGrossSalary - 253414) * 0.33);
			return tax;
		}
		else return tax;
	}
}
