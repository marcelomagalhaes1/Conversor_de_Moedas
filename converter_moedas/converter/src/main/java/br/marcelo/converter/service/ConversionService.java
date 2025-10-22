package br.marcelo.converter.service;

import br.marcelo.converter.exception.ConversionRateNotFoundException;
import br.marcelo.converter.exception.NegativeAmountNotAllowedException;
import br.marcelo.converter.exception.UnsupportedUnitException;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
public class ConversionService {

    private static final Set<String> SUPPORTED_CURRENCIES = Set.of("USD", "BRL", "EUR");
    private static final Set<String> SUPPORTED_TEMP_UNITS = Set.of("C", "F");

    private static final Map<String, Double> CURRENCY_RATES = Map.of(
            "USD_BRL", 5.25,
            "BRL_USD", 1 / 5.25,
            "USD_EUR", 0.92,
            "EUR_USD", 1 / 0.92,
            "BRL_EUR", 0.17,
            "EUR_BRL", 1 / 0.17
    );

    public double convertCurrency(String from, String to, double amount) {
        validateAmount(amount);
        validateCurrency(from);
        validateCurrency(to);

        if (from.equals(to)) {
            return amount;
        }

        String rateKey = from + "_" + to;
        Double rate = CURRENCY_RATES.get(rateKey);

        if (rate == null) {
            throw new ConversionRateNotFoundException("Taxa de conversão não encontrada para " + from + " -> " + to);
        }

        return amount * rate;
    }

    public double convertTemperature(String from, String to, double value) {
        validateTemperatureUnit(from);
        validateTemperatureUnit(to);

        if (from.equals(to)) {
            return value;
        }

        if ("C".equals(from) && "F".equals(to)) {
            // Celsius para Fahrenheit
            return (value * 9 / 5) + 32;
        } else if ("F".equals(from) && "C".equals(to)) {
            // Fahrenheit para Celsius
            return (value - 32) * 5 / 9;
        }

        throw new UnsupportedUnitException("Conversão de temperatura não suportada para " + from + " -> " + to);
    }

    private void validateAmount(double amount) {
        if (amount < 0) {
            throw new NegativeAmountNotAllowedException("Valor/montante não pode ser negativo.");
        }
        if (amount > 1_000_000) {
            throw new IllegalArgumentException("Valor excede o limite máximo permitido de 1,000,000.");
        }
    }

    private void validateCurrency(String currency) {
        if (!SUPPORTED_CURRENCIES.contains(currency.toUpperCase())) {
            throw new UnsupportedUnitException("Moeda não suportada: " + currency);
        }
    }

    private void validateTemperatureUnit(String unit) {
        if (!SUPPORTED_TEMP_UNITS.contains(unit.toUpperCase())) {
            throw new UnsupportedUnitException("Unidade de temperatura não suportada: " + unit);
        }
    }
}