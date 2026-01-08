package com.travel.holiday.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Collections;
import java.util.Optional;

import com.travel.holiday.entity.HolidayPackage;
import com.travel.holiday.repository.HolidayPackageRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PackageServiceTest {

    @Mock
    private HolidayPackageRepository repository;

    @InjectMocks
    private PackageServiceImpl service;

    @Test
    void getAllPackagesTest() {
        when(repository.findAll()).thenReturn(Collections.emptyList());

        assertNotNull(service.getAllPackages());
    }

    @Test
    void getPackageByIdTest() {
        when(repository.findById(anyLong()))
                .thenReturn(Optional.of(new HolidayPackage()));

        assertNotNull(service.getPackageById(1L));
    }
}
