package com.iispl.service;

import com.iispl.entity.Customer;

public class CustomerService {

	public static Customer[] createCustomerList() {
		Customer[] customerArray = new Customer[3];
		customerArray[0] = new Customer("CUS100","Siddhu","Gold");
		customerArray[1] = new Customer("CUS101","Balu","Silver");
		return customerArray;
	}
	
	public static void DisplayCustomerArray(Customer[] customerArray ) {
		try {
				System.out.println(customerArray[3]);
				
				
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Completed saving data");
		}
	}
}
