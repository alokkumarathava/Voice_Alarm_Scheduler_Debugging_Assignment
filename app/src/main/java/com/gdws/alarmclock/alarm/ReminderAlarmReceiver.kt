package com.gdws.alarmclock.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.gdws.alarmclock.alarm.AlarmScheduler
import com.gdws.alarmclock.alarm.RepeatTypeHelper
import com.gdws.alarmclock.room.ReminderDao
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class ReminderAlarmReceiver : BroadcastReceiver() {

    @Inject lateinit var reminderDao: ReminderDao
    @Inject lateinit var alarmScheduler: AlarmScheduler
    @Inject lateinit var reminderSpeaker: ReminderSpeaker

    override fun onReceive(context: Context, intent: Intent) {
        val reminderId = intent.getIntExtra(EXTRA_REMINDER_ID, -1)
        if (reminderId == -1) return

        val pendingResult = goAsync()

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val reminder = reminderDao.getReminderById(reminderId) ?: return@launch
                if (!reminder.isActive) return@launch

                reminderSpeaker.speak(context, reminder.message)

                val next = RepeatTypeHelper.nextTrigger(
                    currentMillis = System.currentTimeMillis(),
                    repeatType = reminder.repeatType
                )

                if (next == null) {
                    reminderDao.updateReminder(reminder.copy(isActive = false))
                } else {
                    val updated = reminder.copy(triggerAtMillis = next)
                    reminderDao.updateReminder(updated)
                    alarmScheduler.schedule(updated)
                }
            } finally {
                pendingResult.finish()
            }
        }
    }


    companion object {
        const val EXTRA_REMINDER_ID = "extra_reminder_id"
    }
}
