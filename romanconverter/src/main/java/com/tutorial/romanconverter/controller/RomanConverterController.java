package com.tutorial.romanconverter.controller;


import org.springframework.format.number.NumberFormatAnnotationFormatterFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tutorial.romanconverter.dto.RequestDTO;
import com.tutorial.romanconverter.model.IntegerConverter;
import com.tutorial.romanconverter.model.RomanConverter;




@Controller
public class RomanConverterController {
    public boolean isValidRoman(String roman) {
        return roman.toUpperCase().matches("^[IVXLCDM]+$");
    }    

    @GetMapping(value = "/")
    public String home(Model model) {
        return "view-home.html";
    }

    @GetMapping(value = "/about-me")
    public String aboutme(Model model) {
        model.addAttribute("nama", "Galen Taris Bariqi");
        model.addAttribute("npm", "2206029052");
        return "about-me.html";
    }

    private String getRomanConverterPage(String roman, Model model) {
        if (!isValidRoman(roman)) {
            return "error.html";
        }
        System.out.println(roman);
        try {
            int temp = Integer.parseInt(roman);
            if (temp < 0) {
                
            }
        } catch (NumberFormatException e) {
            
        }
        final RomanConverter romanConverter = new RomanConverter(roman);
        model.addAttribute("romanConverter", romanConverter);
        return "view-conversion-result.html";
    }

    @GetMapping(value = "/roman-converter/{roman}")
    public String romanConverterWithPathVariable(@PathVariable(value = "roman") String roman, Model model) {
        return getRomanConverterPage(roman, model);
    }

    @GetMapping(value = "/roman-converter")
    public String romanConverterWithReqParam(@RequestParam(value = "roman") String roman, Model model) {
        return getRomanConverterPage(roman, model);
    }

    @GetMapping(value = "/convert")
    public String getRomanCoverterWithView(Model model) {
        var requestDTO = new RequestDTO();
        model.addAttribute("requestDTO", requestDTO);
        return "form.html";
    }

    // @PostMapping(value = "/convert")
    // public String postRomanConverterWithView(
    //     @ModelAttribute RequestDTO requestDTO, Model model
    // ) {
    //     String romanFromView = requestDTO.getRoman();
    //     return getRomanConverterPage(romanFromView, model);
    // }
    @PostMapping(value = "/convert")
    public String handleConversion(@ModelAttribute RequestDTO requestDTO, Model model) {
        String input = requestDTO.getRoman().trim().toUpperCase();
        if (input.matches("^[IVXLCDM]+$")) {
            RomanConverter romanConverter = new RomanConverter(input);
            model.addAttribute("result", romanConverter.convertRomanToDecimal());
            model.addAttribute("input", input);
            model.addAttribute("type", "Roman to Decimal");
        } else {
            try {
                int number = Integer.parseInt(input);
                if (number > 0) { 
                    IntegerConverter integerConverter = new IntegerConverter(number);
                    model.addAttribute("result", integerConverter.convertIntegerToRoman());
                    model.addAttribute("input", number);
                    model.addAttribute("type", "Integer to Roman");
                } else {
                    model.addAttribute("error", "Please enter a positive integer for Roman conversion.");
                    return "error";  
                }
            } catch (NumberFormatException e) {
                model.addAttribute("error", "Invalid input. Please enter a valid Roman numeral or integer.");
                return "error";
            }
        }
        return "new-view-conversion-result"; 
    }
}


