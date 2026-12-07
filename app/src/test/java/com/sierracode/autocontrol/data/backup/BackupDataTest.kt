package com.sierracode.autocontrol.data.backup

import com.sierracode.autocontrol.data.local.AUTO_CONTROL_DATABASE_VERSION
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class BackupDataTest {

    @Test
    fun `default backup schema matches the Room database version`() {
        val backup = BackupData(
            exportedAt = 0L,
            vehicles = emptyList(),
            expenses = emptyList(),
            fuelDetails = emptyList(),
            maintenanceDetails = emptyList(),
            documents = emptyList()
        )

        assertEquals(AUTO_CONTROL_DATABASE_VERSION, backup.schemaVersion)
    }
}
