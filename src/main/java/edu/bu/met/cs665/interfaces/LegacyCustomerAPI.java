package edu.bu.met.cs665.interfaces;

/**
 * Legacy system interface that simulates reading customer data 
 * from an external USB drive as binary files.
 */
public interface LegacyCustomerAPI {
    /**
     * Retrieve raw binary customer data from disk.
     * @param customerId ID of the customer
     * @return binary data as a byte array
     */
    byte[] getCustomerDataFromDisk(String customerId);
}
