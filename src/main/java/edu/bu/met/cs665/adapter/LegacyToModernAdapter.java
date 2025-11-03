package edu.bu.met.cs665.adapter;

import edu.bu.met.cs665.interfaces.LegacyCustomerAPI;
import edu.bu.met.cs665.interfaces.ModernCustomerAPI;

/**
 * Adapter that allows the new system interface (ModernCustomerAPI)
 * to work with the legacy system implementation.
 */
public class LegacyToModernAdapter implements ModernCustomerAPI {

    private final LegacyCustomerAPI legacySystem;

    public LegacyToModernAdapter(LegacyCustomerAPI legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public String getCustomerData(String customerId) {
        byte[] binaryData = legacySystem.getCustomerDataFromDisk(customerId);
        // Convert binary data to JSON-style String for demonstration
        return "{\"customerData\": \"" + new String(binaryData) + "\"}";
    }
}
