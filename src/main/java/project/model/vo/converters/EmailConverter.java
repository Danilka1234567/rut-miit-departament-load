package project.model.vo.converters;

import jakarta.persistence.Converter;
import project.model.vo.Email;

import java.util.function.Function;

@Converter
public class EmailConverter extends BaseConverter<Email>{
    @Override
    protected Function<String, Email> getFactory() {
        return Email::new;
    }
}
