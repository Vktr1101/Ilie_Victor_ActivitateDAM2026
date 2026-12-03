package com.example.lab10;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Ventilator.class}, version = 1)
public abstract class VentilatorDB extends RoomDatabase {
    private static VentilatorDB instance;
    public abstract VentilatorDAO getVentilatorDAO();

    public static synchronized VentilatorDB getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            VentilatorDB.class,
                            "ventilatoare.db"
                    )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}