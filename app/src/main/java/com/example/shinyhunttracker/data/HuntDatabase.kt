package com.example.shinyhunttracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [HuntEntity::class],
    version = 1,
    exportSchema = false
)
abstract class HuntDatabase : RoomDatabase() {

    abstract fun huntDao(): HuntDao

    companion object {

        @Volatile
        private var INSTANCE: HuntDatabase? = null

        fun getDatabase(context: Context): HuntDatabase {

            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HuntDatabase::class.java,
                    "hunt_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }

}