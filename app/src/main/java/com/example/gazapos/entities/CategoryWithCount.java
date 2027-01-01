package com.example.gazapos.entities;

import androidx.room.Embedded;

public class CategoryWithCount {
    @Embedded
    public Category category;
    public int productCount;
}
