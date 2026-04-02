package com.inf.CSCB869_pharmacy.data.service;

import com.inf.CSCB869_pharmacy.data.entity.Doctor;

import java.util.List;
import java.util.Optional;

public interface DoctorService {

    List<Doctor> getDoctors();

    Optional<Doctor> getDoctor(Long id);

    Doctor createDoctor(Doctor doctor);

    Doctor updateDoctor(Doctor doctor, Long id);

    void deleteDoctor(Long id);

    List<Doctor> getAllDoctorsByName(String name);

    List<Doctor> getAllDoctorsByNameContains(String name);
}