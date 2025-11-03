package edu.bu.met.cs665.adapter;

import edu.bu.met.cs665.interfaces.LegacyCustomerAPI;
import edu.bu.met.cs665.interfaces.ModernCustomerAPI;
import edu.bu.met.cs665.legacy.LegacyCustomerSystem;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdapterPatternTest {

    // Spy/fake legacy to verify delegation
    static class SpyLegacy implements LegacyCustomerAPI {
        int callCount = 0;
        String lastId = null;

        @Override
        public byte[] getCustomerDataFromDisk(String customerId) {
            callCount++;
            lastId = customerId;
            return ("Legacy_Binary_Data_For_" + customerId).getBytes();
        }
    }

    @Test
    @DisplayName("Adapter should return JSON-like string and not null")
    void adapterReturnsJsonString() {
        SpyLegacy spy = new SpyLegacy();
        ModernCustomerAPI adapter = new LegacyToModernAdapter(spy);

        String result = adapter.getCustomerData("C001");

        assertNotNull(result);
        assertTrue(result.startsWith("{") && result.endsWith("}"),
                "Adapter should return JSON-like wrapper");
        assertTrue(result.contains("Legacy_Binary_Data_For_C001"),
                "Payload should include legacy binary content as string");
    }

    @Test
    @DisplayName("Adapter should delegate to legacy API exactly once with same customerId")
    void adapterDelegatesOnceWithCorrectId() {
        SpyLegacy spy = new SpyLegacy();
        ModernCustomerAPI adapter = new LegacyToModernAdapter(spy);

        adapter.getCustomerData("C002");

        assertEquals(1, spy.callCount, "Legacy API should be called exactly once");
        assertEquals("C002", spy.lastId, "Legacy API should receive the same customerId");
    }

    @Test
    @DisplayName("Adapter works with real LegacyCustomerSystem mock (integration style)")
    void adapterWorksWithRealLegacyImplementation() {
        LegacyCustomerSystem realLegacy = new LegacyCustomerSystem();
        ModernCustomerAPI adapter = new LegacyToModernAdapter(realLegacy);

        String json = adapter.getCustomerData("C003");

        assertTrue(json.contains("Legacy_Binary_Data_For_C003"),
                "Should contain transformed legacy data");
    }

    @Test
    @DisplayName("Adapter handles empty id gracefully")
    void adapterHandlesEmptyId() {
        SpyLegacy spy = new SpyLegacy();
        ModernCustomerAPI adapter = new LegacyToModernAdapter(spy);

        String json = adapter.getCustomerData("");

        assertNotNull(json);
        assertEquals(1, spy.callCount);
        assertEquals("", spy.lastId);
    }
}
