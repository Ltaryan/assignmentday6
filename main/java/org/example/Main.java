package org.example;
import org.example.exceptions.customerNotFoundException;
import org.example.model.Customer;
import org.example.service.PolicyService;

public class Main {
    public static void main(String[] args) {

        PolicyService policyService = PolicyService.getInstance();

        Customer cust1 = new Customer("CUST001", "Aman Sharma", 45);
        Customer cust2 = new Customer("CUST002", "Riya Singh", 30);
        policyService.addCustomer(cust1);
        policyService.addCustomer(cust2);

        try {
            policyService.addPolicy("CUST001", "life", "LIF001", 10000, 15);
            policyService.addPolicy("CUST001", "health", "HEA001", 5000, 10);
            policyService.addPolicy("CUST002", "term", "TRM001", 2000, 20);
        } catch (customerNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }

        System.out.println();
        policyService.listAllCustomers();
        System.out.println();
        try {
            double maturityAmount = policyService.calculateTotalMaturityAmount("CUST001");
            System.out.printf("Total maturity amount for CUST001: %.2f%n", maturityAmount);
        } catch (customerNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }

        System.out.println();
        policyService.displayAllCustomersSortedByName();

        System.out.println();
        policyService.displayAllPoliciesSortedByPremium();

        System.out.println();
        policyService.removePolicy("CUST001", "HEA001");
        policyService.removeCustomer("CUST002");

        System.out.println("\n--- Final Customer List ---");
        policyService.listAllCustomers();
    }
}