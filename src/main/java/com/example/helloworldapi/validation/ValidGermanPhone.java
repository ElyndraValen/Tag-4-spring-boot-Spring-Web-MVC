package com.example.helloworldapi.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

/**
 * Custom Validation Annotation für deutsche Telefonnummern
 * 
 * Erlaubte Formate:
 * - +49-151-12345678
 * - 0151-12345678
 * - +49 151 12345678
 * - 0151/12345678
 * 
 * @author Elyndra Valen, Java Fleet Systems Consulting
 */
@Documented
@Constraint(validatedBy = GermanPhoneValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidGermanPhone {
    
    String message() default "Ungültige deutsche Telefonnummer (Format: +49-151-12345678 oder 0151-12345678)";
    
    Class<?>[] groups() default {};
    
    Class<? extends Payload>[] payload() default {};
}
