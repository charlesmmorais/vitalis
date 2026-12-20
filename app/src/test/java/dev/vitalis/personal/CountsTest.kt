package dev.vitalis.personal

import java.time.Instant
import org.junit.Assert.*
import org.junit.Test

class CountsTest {
    @Test fun empty() = assertTrue(Counts().byApp.isEmpty())
    @Test fun multipleSourcesOutOfOrder() {
        val stats = Counts()
        val time = Instant.EPOCH
        stats.add("a", time.plusSeconds(1))
        stats.add("b", time)
        stats.add("a", time)
        assertEquals(Row(2, time.plusSeconds(1)), stats.byApp["a"])
        assertEquals(Row(1, time), stats.byApp["b"])
    }
}
