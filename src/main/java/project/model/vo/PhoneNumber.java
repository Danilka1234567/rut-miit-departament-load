package project.model.vo;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.EqualsAndHashCode;

import java.util.regex.Pattern;

@EqualsAndHashCode(callSuper = true)
public class PhoneNumber extends BaseVo{

    private final static Pattern RUSSIAN_PHONE_NUMBER = Pattern.compile("^\\+79\\d{9}$");

    @JsonCreator
    public PhoneNumber(String value) {
        super(value);
    }

    @Override
    protected boolean isValid(String value) {

        if (value == null || value.isBlank())
            return false;

        return RUSSIAN_PHONE_NUMBER.matcher(value).matches();
    }
}
