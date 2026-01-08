package com.travel.holiday.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.travel.holiday.entity.HolidayPackage;
import com.travel.holiday.exception.ResourceNotFoundException;
import com.travel.holiday.repository.HolidayPackageRepository;

@Service
public class PackageServiceImpl implements PackageService {

    private static final Logger logger =
            LogManager.getLogger(PackageServiceImpl.class);

    private HolidayPackageRepository repository;

    public PackageServiceImpl(HolidayPackageRepository repository) {
        this.repository = repository;
    }

    public List<HolidayPackage> getAllPackages() {
        return repository.findAll();
    }

    public HolidayPackage getPackageById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Package not found"));
    }

    // ✅ save package
    public HolidayPackage savePackage(HolidayPackage holidayPackage) {
        logger.info("Saving holiday package");
        return repository.save(holidayPackage);
    }
}
