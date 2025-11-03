package edu.bu.met.cs665.legacy;

import edu.bu.met.cs665.interfaces.LegacyCustomerAPI;

/**
 * Mock implementation of the legacy system.
 */
public class LegacyCustomerSystem implements LegacyCustomerAPI {

    @Override
    public byte[] getCustomerDataFromDisk(String customerId) {
        System.out.println("Reading customer data from USB disk for ID: " + customerId);
        return ("Legacy_Binary_Data_For_" + customerId).getBytes();
    }
}
