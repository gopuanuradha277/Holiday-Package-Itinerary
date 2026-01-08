package com.travel.holiday.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.travel.holiday.entity.HolidayPackage;
import com.travel.holiday.service.PackageService;

@RestController
@RequestMapping("/api/packages")
public class PackageController {

    private PackageService service;

    public PackageController(PackageService service) {
        this.service = service;
    }

    // GET all packages
    @GetMapping("/{id}")
    public List<HolidayPackage> getAllPackages() {
        return service.getAllPackages();
    }

    // GET itinerary by package id
    @GetMapping("/{id}/itinerary")
    public HolidayPackage getItinerary(@PathVariable Long id) {
        return service.getPackageById(id);
    }

    // ✅ ADD PACKAGE USING JSON
    @PostMapping("/add")
    public HolidayPackage addPackage(@RequestBody HolidayPackage holidayPackage) {
        return service.savePackage(holidayPackage);
    }
}
