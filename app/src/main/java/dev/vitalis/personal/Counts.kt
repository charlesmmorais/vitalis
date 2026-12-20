package dev.vitalis.personal

import java.time.Instant

data class Row(val count: Int, val latest: Instant)

class Counts {
    val byApp = sortedMapOf<String, Row>()

    fun add(app: String, time: Instant) {
        val old = byApp[app]
        byApp[app] = if (old == null) Row(1, time)
            else Row(old.count + 1, maxOf(old.latest, time))
    }
}
