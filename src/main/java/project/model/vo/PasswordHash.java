package project.model.vo;


import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
public class PasswordHash extends BaseVo {

    @JsonCreator
    public PasswordHash(String value) {
        super(value);
    }

    @Override
    protected boolean isValid(String value) {
        return ! (value == null || value.length() != 60 || value.isBlank());
    }
}
