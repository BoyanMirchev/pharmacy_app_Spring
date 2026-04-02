package com.inf.CSCB869_pharmacy.web.view;

import com.inf.CSCB869_pharmacy.data.entity.Medicine;
import com.inf.CSCB869_pharmacy.data.service.MedicineService;
import com.inf.CSCB869_pharmacy.dto.CreateMedicineDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/ui/medicines")
public class MedicineViewController {

    private final MedicineService medicineService;

    // READ: list all medicines (HTML)
    @GetMapping
    public String listMedicines(Model model) {
        List<Medicine> medicines = medicineService.getMedicines();
        model.addAttribute("medicines", medicines);
        return "medicines/medicines";
    }

    // READ: view single medicine (optional page)
    @GetMapping("/{id}")
    public String viewMedicine(@PathVariable Long id, Model model) {
        Medicine medicine = medicineService.getMedicine(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid medicine id: " + id));
        model.addAttribute("medicine", medicine);
        return "medicines/view-medicine";
    }

    // CREATE: show form
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("createMedicineDTO", new CreateMedicineDTO());
        return "medicines/create-medicine";
    }

    // CREATE: handle submit
    @PostMapping("/create")
    public String createMedicine(@Valid @ModelAttribute("createMedicineDTO") CreateMedicineDTO createMedicineDTO,
                                 BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "medicines/create-medicine";
        }
        medicineService.createMedicine(createMedicineDTO);
        return "redirect:/ui/medicines";
    }

    // UPDATE: show edit form
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Medicine medicine = medicineService.getMedicine(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid medicine id: " + id));
        model.addAttribute("medicineId", id);
        model.addAttribute("createMedicineDTO", toCreateMedicineDTO(medicine));
        return "medicines/edit-medicine";
    }

    // UPDATE: handle submit
    @PostMapping("/{id}/edit")
    public String updateMedicine(@PathVariable Long id,
                                 @Valid @ModelAttribute("createMedicineDTO") CreateMedicineDTO createMedicineDTO,
                                 BindingResult bindingResult,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("medicineId", id);
            return "medicines/edit-medicine";
        }
        medicineService.updateMedicine(createMedicineDTO, id);
        return "redirect:/ui/medicines";
    }

    // DELETE
    @PostMapping("/{id}/delete")
    public String deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return "redirect:/ui/medicines";
    }

    private CreateMedicineDTO toCreateMedicineDTO(Medicine medicine) {
        CreateMedicineDTO createMedicineDTO = new CreateMedicineDTO();
        createMedicineDTO.setName(medicine.getName());
        createMedicineDTO.setAgeAppropriateness(medicine.getAgeAppropriateness());
        createMedicineDTO.setNeedsRecipe(medicine.isNeedsRecipe());
        createMedicineDTO.setCategory(medicine.getCategory());
        createMedicineDTO.setPrice(medicine.getPrice());
        return createMedicineDTO;
    }
}
