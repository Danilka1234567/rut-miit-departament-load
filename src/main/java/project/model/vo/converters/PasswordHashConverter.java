package project.model.vo.converters;

import jakarta.persistence.Converter;
import project.model.vo.Password;
import project.model.vo.PasswordHash;

import java.util.function.Function;

@Converter
public class PasswordHashConverter extends BaseConverter<PasswordHash> {
    @Override
    protected Function<String, PasswordHash> getFactory() {
        return PasswordHash::new;
    }
}
