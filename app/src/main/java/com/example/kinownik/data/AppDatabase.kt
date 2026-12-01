package com.example.kinownik.data

import android.content.Context
import androidx.room.Database
import androidx.room.InvalidationTracker
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters

class Converters {
    @TypeConverter
    fun typeToString(type: TitleType): String {
        return type.name
    }

    @TypeConverter
    fun stringToType(value: String): TitleType {
        return TitleType.valueOf(value)
    }

    @TypeConverter
    fun statusToString(status: TitleStatus): String {
        return status.name
    }

    @TypeConverter
    fun stringToStatus(value: String): TitleStatus {
        return TitleStatus.valueOf(value)
    }
}

@Database(
    entities = [Title::class, Session::class, Place::class, Genre::class, TitleGenre::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): KinownikDao

    open override fun clearAllTables() {
    }

    open override fun createInvalidationTracker(): InvalidationTracker {
        error("Nie używane")
    }

    companion object {
        private var instance: AppDatabase? = null

        fun open(context: Context): AppDatabase {
            val current = instance
            if (current != null) {
                return current
            }
            val created = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "kinownik.db"
            )
                .fallbackToDestructiveMigration(dropAllTables = true)
                .build()
            instance = created
            return created
        }
    }
}
