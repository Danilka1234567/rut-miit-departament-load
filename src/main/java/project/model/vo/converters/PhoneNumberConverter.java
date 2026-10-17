package project.model.vo.converters;

import jakarta.persistence.Converter;
import project.model.vo.PhoneNumber;

import java.util.function.Function;

@Converter
public class PhoneNumberConverter extends BaseConverter<PhoneNumber> {

    @Override
    protected Function<String, PhoneNumber> getFactory() {
        return PhoneNumber::new;
    }

}
