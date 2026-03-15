package com.gdws.alarmclock.alarm

import java.text.SimpleDateFormat
import java.util.Locale

object ReminderDateTimeParser {

    private val formatter = SimpleDateFormat("dd MMM yyyy hh:mm a", Locale.getDefault())

    fun toMillis(dateText: String, timeText: String): Long {
        val parsed = formatter.parse("$dateText $timeText")
            ?: throw IllegalArgumentException("Invalid date/time")
        return parsed.time
    }
}
