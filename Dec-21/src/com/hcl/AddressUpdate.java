package com.hcl;
 /**
  * check the valid document to update the adhar details
  */
public class AddressUpdate {
	
	public static void update(boolean isElecBill,boolean isWaterBill,boolean isMarksheetAvail) {
		
		if((isElecBill || isWaterBill) && isMarksheetAvail)
		  {
			System.out.println("u can elegible to update both dob and address");
		  }
		    else if(isMarksheetAvail) {
		    	System.out.println("you can elegible to update DOB only");
		    } 
		       else if(isElecBill || isWaterBill){
		    	   System.out.println("you can elegible to update address only");
		       }else {
		    	   System.out.println("insufficient document unable to update anything");
		       }
	
		   

}
}
