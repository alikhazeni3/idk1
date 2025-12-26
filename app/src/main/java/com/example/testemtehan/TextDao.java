package com.example.testemtehan;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface TextDao {

    @Insert
    void insert(TextEntity text);

    @Query("SELECT * FROM texts ORDER BY id DESC")
    List<TextEntity> getAll();
}

