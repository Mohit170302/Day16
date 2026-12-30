package com.google;

public class Amazon {
	String name;
	String order;
	int quantity;

	Amazon(String _name, String _order, int _quantity) {   //args constructor auto call when this class object is created
		this.name = _name;
		this.order = _order;
		this.quantity = _quantity;
	}

	public void order() {
		if (quantity >= 3) {
			System.out.println("Name:" + name + "," + "Order:" + order + "," + "Quantity:" + quantity+" [order placed]");
		} else {
			System.out.println("u need to buy min quantity of 4 piece");
		}
	}

}
