package com.hcl;

// calculate final salary after tax deduction
public class TaxOnSalary {

     	long finalSalary=0;
		int taxRate=0;
		
		public long tax(long salary) {
			
			if(salary>400000 && salary<600000)
			  {
				taxRate=5;
			  }
			else if(salary>600000 && salary<800000)
			  {
				taxRate=8;
			  }
			else {
				taxRate=10;
			    }
			finalSalary=salary-(salary*taxRate/100);
			return finalSalary;
				
			
		}

	}



