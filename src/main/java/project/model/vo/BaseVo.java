package project.model.vo;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import project.model.exceptions.ValidationError;

import java.util.Map;

@EqualsAndHashCode
@Getter
public abstract class BaseVo {

    protected String value;

    public BaseVo(String value){

        if (value == null || ! isValid(value)){
            throw new ValidationError(
                  "Invalid format",
                  getClass().getSimpleName().toLowerCase(),
                  ""
            );
        }

        this.value = value;
    }

    protected abstract boolean isValid(String value);
}
