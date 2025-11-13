package org.alfonso.springcloud.msvc.usuarios.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.alfonso.springcloud.msvc.usuarios.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;

public class ExistUserValidation implements ConstraintValidator<ExistUser, String> {
    @Autowired
    private UsuarioService service;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (service != null) {
            return !service.existePorEmail(value);
        }
        return true;
    }
}
