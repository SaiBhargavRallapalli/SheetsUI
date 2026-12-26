package com.rsb.sheetsui.domain.util

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AuditTrailTest {

    @Test
    fun plainExpenseSheetGetsNoAuditColumn() {
        assertFalse(AuditTrail.supportsAudit(listOf("Date", "Category", "Amount")))
    }

    @Test
    fun customerEmailColumnIsNotAnAuditColumn() {
        assertFalse(AuditTrail.supportsAudit(listOf("Name", "Email", "Phone")))
    }

    @Test
    fun explicitAuditHeadersAreRecognised() {
        assertTrue(AuditTrail.supportsAudit(listOf("Item", "Amount", "Updated By")))
        assertTrue(AuditTrail.supportsAudit(listOf("Item", "Audit Trail")))
        assertTrue(AuditTrail.supportsAudit(listOf("entered by")))
    }

    @Test
    fun blankHeadersAreIgnored() {
        assertFalse(AuditTrail.supportsAudit(listOf("", "  ", "Amount")))
    }
}
