package com.gdws.alarmclock.alarm

import java.util.Calendar

object RepeatTypeHelper {

    fun nextTrigger(currentMillis: Long, repeatType: String): Long? {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = currentMillis
        }

        when (repeatType) {
            "Once" -> return null
            "Every 5 minutes" -> calendar.add(Calendar.MINUTE, 5)
            "Daily" -> calendar.add(Calendar.DAY_OF_YEAR, 1)
            "Weekly" -> calendar.add(Calendar.WEEK_OF_YEAR, 1)
            "Monthly" -> calendar.add(Calendar.MONTH, 1)
            else -> return null
        }

        return calendar.timeInMillis
    }
}
