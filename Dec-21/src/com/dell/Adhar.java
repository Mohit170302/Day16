package com.dell;

import com.hcl.AddressUpdate;

public class Adhar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean isElecBill=Boolean.parseBoolean(args[0]);
		boolean isWaterBill=Boolean.parseBoolean(args[1]);
		boolean isMarksheetAvail=Boolean.parseBoolean(args[2]);
		//call the static method of other class in other package by its class name
		
		AddressUpdate.update(isElecBill,isWaterBill,isMarksheetAvail);

	}

}
