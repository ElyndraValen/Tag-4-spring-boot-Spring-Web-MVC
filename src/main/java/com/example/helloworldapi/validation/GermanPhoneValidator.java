package com.example.helloworldapi.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Validator-Implementierung für deutsche Telefonnummern
 * 
 * Validierungslogik:
 * - Null oder leer = valid (nutze @NotBlank für Pflichtfeld)
 * - Entfernt Whitespace, -, / für Validierung
 * - Prüft Format: +49 oder 0 am Anfang
 * - Mindestens 4, maximal 20 Zeichen nach Präfix
 * 
 * @author Elyndra Valen, Java Fleet Systems Consulting
 */
public class GermanPhoneValidator implements ConstraintValidator<ValidGermanPhone, String> {

    private static final String PATTERN = "^(\\+49|0)[1-9]\\d{1,14}$|^(\\+49|0)[1-9][\\d\\s\\-/]{4,20}$";

    @Override
    public void initialize(ValidGermanPhone constraintAnnotation) {
        // Keine Initialisierung nötig
    }

    @Override
    public boolean isValid(String phone, ConstraintValidatorContext context) {
        // Null oder leer ist okay (verwende @NotBlank für Pflicht)
        if (phone == null || phone.trim().isEmpty()) {
            return true;
        }

        // Entferne Whitespace, -, / für Validierung
        String cleaned = phone.replaceAll("[\\s\\-/]", "");
        
        return cleaned.matches(PATTERN);
    }
}
