package com.rsb.sheetsui.domain.util

/**
 * Decides whether a sheet has a column meant to record who changed a row.
 *
 * The app used to append "email | timestamp" to every row it wrote, which silently added a
 * new column to sheets that never asked for one (and put the user's email in it). Now the
 * audit trail is only written when the sheet itself has such a column.
 */
object AuditTrail {

    private val AUDIT_HEADERS = listOf(
        "audit",
        "updated by",
        "modified by",
        "last edited by",
        "entered by",
        "added by"
    )

    fun supportsAudit(headers: List<String>): Boolean = headers.any { header ->
        val h = header.lowercase().trim()
        h.isNotEmpty() && AUDIT_HEADERS.any { h == it || h.contains(it) }
    }
}
