package org.example.Common

import java.util.concurrent.atomic.AtomicInteger

object GeneradorTickets {
    private val ultimId = AtomicInteger(0)
    fun seguentId() = ultimId.incrementAndGet()
}