package com.example.storedata.service;

import com.example.storedata.model.entity.Items;


import java.util.List;

public interface ItemsService {
     Items createItem(Items item);

     List<Items> getAllItems();

     Items getItemById(Long id);

     List<Items> getItemsByCategory(Long categoryId);

     List<Items> searchItemsByName(String name);

     Items updateItem(Long id, Items item);

    void deleteItem(Long id);
}
