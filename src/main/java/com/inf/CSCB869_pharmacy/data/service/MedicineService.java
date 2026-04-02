package com.inf.CSCB869_pharmacy.data.service;

import com.inf.CSCB869_pharmacy.data.entity.Medicine;
import com.inf.CSCB869_pharmacy.dto.CreateMedicineDTO;

import java.util.List;
import java.util.Optional;

public interface MedicineService {

    List<Medicine> getMedicines();

    Optional<Medicine> getMedicine(Long id);

    Medicine createMedicine(CreateMedicineDTO createMedicineDTO);

    Medicine updateMedicine(CreateMedicineDTO createMedicineDTO, long id);

    void deleteMedicine(Long id);

}
