package com.travel.holiday.service;

import java.util.List;
import com.travel.holiday.entity.HolidayPackage;

public interface PackageService {

    List<HolidayPackage> getAllPackages();

    HolidayPackage getPackageById(Long id);

    // ✅ new method
    HolidayPackage savePackage(HolidayPackage holidayPackage);
}
