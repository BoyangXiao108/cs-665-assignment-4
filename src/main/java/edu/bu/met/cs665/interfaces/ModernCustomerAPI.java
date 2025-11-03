package edu.bu.met.cs665.interfaces;

/**
 * Modern system interface that retrieves customer data 
 * through HTTPS REST API.
 */
public interface ModernCustomerAPI {
    /**
     * Retrieve customer data as a JSON string.
     * @param customerId ID of the customer
     * @return customer data in JSON format
     */
    String getCustomerData(String customerId);
}
