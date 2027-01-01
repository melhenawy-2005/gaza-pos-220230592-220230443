package com.example.gazapos.adapters;

import com.example.gazapos.entities.Category;

public interface CategoryListener {
    void onEdit(Category category);
    void onDelete(Category category);
}
