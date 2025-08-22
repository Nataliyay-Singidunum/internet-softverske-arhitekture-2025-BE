package com.example.demo.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ContactNumberValidator implements ConstraintValidator<ContactNumberConstraint, String>{  // constraint validator koji implementira ovu validaciju, atributi su [tip anotacije], [tip podatka nad kojima vrsimo validaciju]

    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {  // implementacija nase validacije, atributi su [vrednst polja koje validira], [kontekst validacije koji se koristi zaprilagodjene poruke validacije ili napredne implementavije logike]
        return s != null && s.matches("[0-9]+") && (s.length() > 8) && (s.length() < 14);
    }

}
