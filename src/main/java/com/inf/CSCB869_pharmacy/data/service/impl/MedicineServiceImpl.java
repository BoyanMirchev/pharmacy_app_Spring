package com.inf.CSCB869_pharmacy.data.service.impl;

import com.inf.CSCB869_pharmacy.data.entity.Medicine;
import com.inf.CSCB869_pharmacy.data.repo.MedicineRepository;
import com.inf.CSCB869_pharmacy.data.service.MedicineService;
import com.inf.CSCB869_pharmacy.dto.CreateMedicineDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;

    public MedicineServiceImpl(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    @Override
    public List<Medicine> getMedicines() {
        return this.medicineRepository.findAll();
    }

    @Override
    public Optional<Medicine> getMedicine(Long id) {
        return this.medicineRepository.findById(id);

    }

    @Override
    public Medicine createMedicine(CreateMedicineDTO createMedicineDTO) {
        Medicine medicine = new Medicine();
        applyDtoToEntity(createMedicineDTO, medicine);
        return this.medicineRepository.save(medicine);
    }

    @Override
    public Medicine updateMedicine(CreateMedicineDTO createMedicineDTO, long id) {
        return this.medicineRepository.findById(id)
                .map(existingMedicine -> {
                    applyDtoToEntity(createMedicineDTO, existingMedicine);
                    return this.medicineRepository.save(existingMedicine);
                })
                .orElseGet(() -> {
                    Medicine newMedicine = new Medicine();
                    applyDtoToEntity(createMedicineDTO, newMedicine);
                    return this.medicineRepository.save(newMedicine);
                });
    }

    @Override
    public void deleteMedicine(Long id){
        this.medicineRepository.deleteById(id);

}

    private void applyDtoToEntity(CreateMedicineDTO dto, Medicine medicine) {
        medicine.setName(dto.getName());
        medicine.setAgeAppropriateness(dto.getAgeAppropriateness());
        medicine.setNeedsRecipe(dto.isNeedsRecipe());
        medicine.setCategory(dto.getCategory());
        medicine.setPrice(dto.getPrice());
    }


}
