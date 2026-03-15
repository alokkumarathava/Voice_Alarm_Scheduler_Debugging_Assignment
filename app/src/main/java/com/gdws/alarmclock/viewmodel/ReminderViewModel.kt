package com.gdws.alarmclock.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gdws.alarmclock.alarm.AlarmScheduler
import com.gdws.alarmclock.alarm.ReminderDateTimeParser
import com.gdws.alarmclock.repository.ReminderRepository
import com.gdws.alarmclock.room.ReminderEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class ReminderViewModel @Inject constructor(
    private val repository: ReminderRepository,
    private val alarmScheduler: AlarmScheduler
) : ViewModel() {

    val reminders = repository.getAllReminders()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addReminder(
        message: String,
        dateText: String,
        timeText: String,
        repeatType: String
    ) {
        viewModelScope.launch {
            val formatter = java.text.SimpleDateFormat(
                "dd MMM yyyy hh:mm a",
                java.util.Locale.getDefault()
            ).apply {
                timeZone = java.util.TimeZone.getTimeZone("UTC")
            }

            val triggerAtMillis = formatter.parse("$dateText $timeText")?.time
                ?: System.currentTimeMillis()

            val id = repository.insertReminder(
                ReminderEntity(
                    message = message,
                    dateText = dateText,
                    timeText = timeText,
                    repeatType = repeatType,
                    triggerAtMillis = triggerAtMillis
                )
            ).toInt()

            val saved = repository.getReminderById(id) ?: return@launch
            if (alarmScheduler.canScheduleExactAlarms()) {
                alarmScheduler.schedule(saved)
            }
        }
    }


    fun deleteReminder(reminder: ReminderEntity) {
        viewModelScope.launch {
            alarmScheduler.cancel(reminder.id)
            repository.deleteReminder(reminder)
        }
    }

    fun canScheduleExactAlarms(): Boolean = alarmScheduler.canScheduleExactAlarms()
}

data class ReminderUiModel(
    val id: Int,
    val message: String,
    val dateText: String,
    val timeText: String,
    val repeatType: String
)

