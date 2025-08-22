package com.example.demo.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented  // mora da se stavi da bude ukljuceno i radi
@Constraint(validatedBy = ContactNumberValidator.class)  // pravi constraint na osnovu klase koju smo mi kreirali, ona implementira logiku za validaciju
@Target( { ElementType.METHOD, ElementType.FIELD } )  // "meta", gde se moze koristiti anotacija - METHOD moze se koristiti za metode, FIELD moze  i za atribute
@Retention(RetentionPolicy.RUNTIME)  // kad je dostupna valiacija - RUNTIME samo tokom izvrsavanja programa

public @interface ContactNumberConstraint {  // interfejs koji oznacava da definisemo novu anotaciju, anotacija mora biti javna
    String message() default "Invalid contact number";  // poruka ako validator uhvati gresku
    Class<?>[] groups() default {};  // grupisanje validacionih pravila, nisam skontala sto - ai objasnio kaze The `groups()` parameter in your constraint annotation allows any custom constraint to be part of these validation groups, making it flexible and reusable across different validation contexts.
    Class<? extends Payload>[] payload() default {};  // prenos nekih dodatnih podataka ili onfo o validaciji, kod slozenih app koristan je za razdvajanje vise tipova validacionih gresaka
}