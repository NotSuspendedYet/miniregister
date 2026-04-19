package ru.fa.miniregister.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.fa.miniregister.domain.RecordEntity;
import ru.fa.miniregister.domain.RecordStatus;
import ru.fa.miniregister.service.RecordService;

@Controller
public class RecordWebController {

    private final RecordService service;

    public RecordWebController(RecordService service) {
        this.service = service;
    }

    @GetMapping("/records")
    public String list(Model model) {
        model.addAttribute("records", service.findAll());
        return "records";
    }

    @GetMapping("/records/new")
    public String newForm(Model model) {
        model.addAttribute("record", new RecordEntity());
        model.addAttribute("statuses", RecordStatus.values());
        return "record-new";
    }

    @PostMapping("/records")
    public String create(@Valid @ModelAttribute("record") RecordEntity record,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", RecordStatus.values());
            return "record-new";
        }
        service.create(record);
        return "redirect:/records";
    }
}
