package com.inf.CSCB869_pharmacy.web.api;

import com.inf.CSCB869_pharmacy.data.entity.Medicine;
import com.inf.CSCB869_pharmacy.data.service.MedicineService;
import com.inf.CSCB869_pharmacy.dto.CreateMedicineDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/medicines")

public class MedicineApiController {

    private final MedicineService medicineService;

    @GetMapping
    public List<Medicine> getMedicines(){
        return this.medicineService.getMedicines();
    }

    @GetMapping("/{id}") // Променлива в пътя - Path variable
    public Optional<Medicine> getMedicine(@PathVariable Long id){
    return this.medicineService.getMedicine(id);
    }

    @PostMapping
    public Medicine createMedicine(@Valid @RequestBody CreateMedicineDTO createMedicineDTO){
        return this.medicineService.createMedicine(createMedicineDTO);
    }

    @PutMapping("/{id}")
    public Medicine updateMedicine(@Valid @RequestBody CreateMedicineDTO createMedicineDTO, @PathVariable long id){
        return this.medicineService.updateMedicine(createMedicineDTO, id);
    }
    @DeleteMapping("/{id}")
    public void deleteMedicine(@PathVariable Long id){
        this.medicineService.deleteMedicine(id);
    }

}
