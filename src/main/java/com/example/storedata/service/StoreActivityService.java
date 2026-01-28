package com.example.storedata.service;

import com.example.storedata.model.entity.StoreActivity;


import java.util.List;

public interface StoreActivityService {
     StoreActivity recordStoreActivity(StoreActivity activity);

     List<StoreActivity> getAllStoreActivities();
}
