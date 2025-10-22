package br.marcelo.converter.controller;

import br.marcelo.converter.dto.ConversionResponse;
import br.marcelo.converter.service.ConversionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/convert")
public class ConversionController {

    @Autowired
    private ConversionService conversionService;

    @GetMapping("/currency")
    public ResponseEntity<ConversionResponse> convertCurrency(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam double amount) {
        
        double convertedValue = conversionService.convertCurrency(from.toUpperCase(), to.toUpperCase(), amount);
        ConversionResponse response = new ConversionResponse(from.toUpperCase(), to.toUpperCase(), amount, convertedValue);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/unit/temperature")
    public ResponseEntity<ConversionResponse> convertTemperature(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam double value) {

        double convertedValue = conversionService.convertTemperature(from.toUpperCase(), to.toUpperCase(), value);
        ConversionResponse response = new ConversionResponse(from.toUpperCase(), to.toUpperCase(), value, convertedValue);

        return ResponseEntity.ok(response);
    }
}