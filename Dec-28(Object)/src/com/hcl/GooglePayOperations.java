package com.hcl;

public class GooglePayOperations {

	String name;
	boolean isLogedIn;
	String operations;

	public GooglePayOperations(String _name, String _operations, boolean _isLogedIn) {
		this.name = _name;
		this.operations = _operations;
		this.isLogedIn = _isLogedIn;
	}

	public void access() {
		System.out.println("name:" + name);
		if (isLogedIn == true) {
			System.out.println("what operation is he perform:" + operations);
		} else {
			System.out.println("log in first");
		}
	}

}
