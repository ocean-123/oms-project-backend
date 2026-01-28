package com.example.storedata.service;

import com.example.storedata.model.entity.OfficeActivity;

import java.util.List;

public interface OfficeActivityService {
     OfficeActivity issueItemToEmployee(OfficeActivity activity);

     List<OfficeActivity> getEmployeeActivities(Long id);
}
