package com.talentamenjulang.ekrutes.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.talentamenjulang.ekrutes.data.entity.TestEntity

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
@Database(
    entities = [TestEntity::class],
    version = 1, exportSchema = false
)
abstract class LocalDb : RoomDatabase() {
    abstract fun localDao(): LocalInterface

    companion object {

        @Volatile
        private var INSTANCE: LocalDb? = null

        fun getInstance(context: Context): LocalDb {
            val tempInstance = INSTANCE
            if (tempInstance != null) {
                return tempInstance
            }
            synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LocalDb::class.java,
                    "ekrutes_db"
                ).build()
                INSTANCE = instance
                return instance
            }
        }
    }
}