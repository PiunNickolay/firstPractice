package ru.nickolay.taskfirst

import kotlin.reflect.KProperty

object TimesCounter {

    private var cached: Long? = null

    fun initialize(time: Long) {
        if (cached == null) {
            cached = time
        } else {
            error("The time has already been set")
        }
    }

    operator fun getValue(thisRef: Any?, property: KProperty<*>): Long {
        return cached ?: error("The time is not set")
    }
}