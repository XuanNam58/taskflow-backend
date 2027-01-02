package org.xuannam.taskflowbackend.common.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Limit the UTF-8 byte length of a string, for consumers that count bytes rather than characters.
 * BCrypt rejects passwords over 72 bytes, and {@code @Size} cannot catch that: "ế" is 1 character but 3 bytes.
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MaxBytesValidator.class)
public @interface MaxBytes {
    String message() default "must be at most {value} bytes";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    int value();
}
