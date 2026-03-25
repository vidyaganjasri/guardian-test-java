package com.guardian;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {

    @Test
    public void testAppStatus() {
        // basic sanity check — always passes
        assertEquals("ok", App.getStatus());
    }

    @Test
    public void testLog4jInitialises() {
        // passes when log4j version exists and is compatible
        // FAILS when log4j version does not exist on Maven central
        Logger logger = LogManager.getLogger(AppTest.class);
        assertNotNull(logger);
    }
}
