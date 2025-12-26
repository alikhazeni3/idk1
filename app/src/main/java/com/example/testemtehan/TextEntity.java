package com.example.testemtehan;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "texts")
public class TextEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String content;

    public TextEntity(String content) {
        this.content = content;
    }
}

