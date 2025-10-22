package br.marcelo.converter.dto;

public class ConversionResponse {
    private String from;
    private String to;
    private double originalValue;
    private double convertedValue;
    private String result;

    public ConversionResponse(String from, String to, double originalValue, double convertedValue) {
        this.from = from;
        this.to = to;
        this.originalValue = originalValue;
        this.convertedValue = convertedValue;
        this.result = String.format("%.2f %s equivale a %.2f %s", originalValue, from, convertedValue, to);
    }
    
    // Getters são necessários para a serialização JSON
    public String getFrom() { return from; }
    public String getTo() { return to; }
    public double getOriginalValue() { return originalValue; }
    public double getConvertedValue() { return convertedValue; }
    public String getResult() { return result; }
}