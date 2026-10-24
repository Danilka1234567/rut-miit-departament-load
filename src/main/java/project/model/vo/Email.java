package project.model.vo;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
public class Email extends BaseVo{

    @JsonCreator
    public Email(String value) {
        super(value);
    }

    @Override
    protected boolean isValid(String value) {
        return ! value.isBlank() && value.contains("@");
    }
}
