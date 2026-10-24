package project.model.vo;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
public class Password extends BaseVo{

    @JsonCreator
    public Password(String value) {
        super(value);
    }

    @Override
    protected boolean isValid(String value) {
        return ! value.isBlank() && value.length() > 6;
    }
}
