package com.example.lab10;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface VentilatorDAO {

    @Insert
    void insertVentilator(Ventilator ventilator);

    @Query("SELECT * FROM ventilatoare")
    List<Ventilator> getAllVentilatoare();

    @Query("SELECT * FROM ventilatoare WHERE marca = :marcaCautata LIMIT 1")
    Ventilator getVentilatorByMarca(String marcaCautata);

    @Query("SELECT * FROM ventilatoare WHERE viteza >= :vitezaMinima")
    List<Ventilator> getVentilatoareByViteza(int vitezaMinima);

    @Update
    void updateVentilator(Ventilator ventilator);

    @Delete
    void deleteVentilator(Ventilator ventilator);

    @Query("DELETE FROM ventilatoare")
    void deleteAll();
}