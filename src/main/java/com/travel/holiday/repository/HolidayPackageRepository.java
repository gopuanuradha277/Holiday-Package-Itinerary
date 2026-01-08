package com.travel.holiday.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.travel.holiday.entity.HolidayPackage;

public interface HolidayPackageRepository
        extends JpaRepository<HolidayPackage, Long> {
}
