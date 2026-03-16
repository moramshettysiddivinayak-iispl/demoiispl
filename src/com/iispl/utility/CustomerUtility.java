package com.iispl.utility;

import com.iispl.entity.Customer;
import com.iispl.service.CustomerService;

public class CustomerUtility {
	public static void main(String[] args) {
		Customer[] customers = CustomerService.createCustomerList();
		CustomerService.DisplayCustomerArray(customers);
	}
}
