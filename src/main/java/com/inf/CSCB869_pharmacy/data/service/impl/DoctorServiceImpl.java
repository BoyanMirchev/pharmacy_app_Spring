package com.inf.CSCB869_pharmacy.data.service.impl;

import com.inf.CSCB869_pharmacy.data.entity.Doctor;
import com.inf.CSCB869_pharmacy.data.repo.DoctorRepository;
import com.inf.CSCB869_pharmacy.data.service.DoctorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public List<Doctor> getDoctors() {
        return this.doctorRepository.findAll();
    }

    @Override
    public Optional<Doctor> getDoctor(Long id) {
        return this.doctorRepository.findById(id);
    }

    @Override
    public Doctor createDoctor(Doctor doctor) {
        return this.doctorRepository.save(doctor);
    }
   // За проекта трябва да има валидация във Фронт енда и Бак енда

    @Override
    public Doctor updateDoctor(Doctor doctor, Long id) {
        return this.doctorRepository.findById(id)
                .map(doctorFromDb -> {
                    doctorFromDb.setName(doctor.getName());
                    return this.doctorRepository.save(doctorFromDb);
                })
                .orElseGet(() -> this.doctorRepository.save(doctor));
    }

    @Override
    public void deleteDoctor(Long id) {
        this.doctorRepository.deleteById(id);
    }

    @Override
    public List<Doctor> getAllDoctorsByName(String name) {
        return this.doctorRepository.findAllByName(name);
    }

    @Override
    public List<Doctor> getAllDoctorsByNameContains(String name) {
        return this.doctorRepository.findAllByNameContains(name);
    }
}