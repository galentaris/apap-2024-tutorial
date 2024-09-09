package com.tutorial.romanconverter.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tutorial.romanconverter.dto.IntegerRequestDTO;
import com.tutorial.romanconverter.model.IntegerConverter;

@Controller
public class IntegerConverterController {

    @GetMapping("/convert-integer")
    public String showIntegerConverterForm(Model model) {
        model.addAttribute("integerRequestDTO", new IntegerRequestDTO());
        return "form-integer-converter";
    }

    @PostMapping("/convert-integer")
    public String convertIntegerToRoman(@ModelAttribute IntegerRequestDTO integerRequestDTO, Model model) {
        IntegerConverter integerConverter = new IntegerConverter(integerRequestDTO.getNumber());
        model.addAttribute("romanNumeral", integerConverter.convertIntegerToRoman());
        return "view-conversion-result-integer";
    }
}
