package com.example.storedata.service.Impl;

import com.example.storedata.model.entity.Items;
import com.example.storedata.repo.CategoryRepository;
import com.example.storedata.repo.ItemsRepository;
import com.example.storedata.service.ItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class ItemsServiceImpl implements ItemsService {

    @Autowired
    private ItemsRepository itemsRepo;

    @Autowired
    private CategoryRepository categoryRepo;

    public Items createItem(Items item) {
        item.setCreatedDate(LocalDateTime.now());
        return itemsRepo.save(item);
    }

    public List<Items> getAllItems() {
        return itemsRepo.findAll();
    }

    public Items getItemById(Long id) {
        return itemsRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
    }

    public List<Items> getItemsByCategory(Long categoryId) {
        return itemsRepo.findByCategoryId(categoryId);
    }

    public List<Items> searchItemsByName(String name) {
        return itemsRepo.findByItemNameContainingIgnoreCase(name);
    }

    public Items updateItem(Long id, Items itemDetails) {
        Items item = itemsRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setItemName(itemDetails.getItemName());
        item.setItemCode(itemDetails.getItemCode());
        item.setCategory(itemDetails.getCategory());
        item.setDescription(itemDetails.getDescription());
        item.setUnit(itemDetails.getUnit());
        item.setUnitPrice(itemDetails.getUnitPrice());

        return itemsRepo.save(item);
    }

    public void deleteItem(Long id) {
        itemsRepo.deleteById(id);
    }
}
