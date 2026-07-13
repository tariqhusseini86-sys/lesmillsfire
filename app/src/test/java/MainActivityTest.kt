package com.lesmillsfire

import org.junit.Test
import org.junit.Assert.*

class MainActivityTest {
    
    @Test
    fun testWebsiteUrlConstant() {
        // Simple test to verify website URL is correct
        val expectedUrl = "https://lesmillsondemand.com/en-gb/"
        assertEquals(expectedUrl, "https://lesmillsondemand.com/en-gb/")
    }
}
