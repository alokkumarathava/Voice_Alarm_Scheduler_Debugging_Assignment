package com.gdws.alarmclock.hilt

import android.content.Context
import androidx.room.Room
import com.gdws.alarmclock.repository.ReminderRepository
import com.gdws.alarmclock.room.ReminderDao
import com.gdws.alarmclock.room.ReminderDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideReminderDatabase(
        @ApplicationContext context: Context
    ): ReminderDatabase {
        return Room.databaseBuilder(
            context,
            ReminderDatabase::class.java,
            "alarm_clock_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideReminderDao(
        database: ReminderDatabase
    ): ReminderDao {
        return database.reminderDao()
    }

    @Provides
    @Singleton
    fun provideReminderRepository(
        reminderDao: ReminderDao
    ): ReminderRepository {
        return ReminderRepository(reminderDao)
    }
}
