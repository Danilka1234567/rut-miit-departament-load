package project.model.vo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import project.model.exceptions.ValidationError;

@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class BaseVo {

    protected String value;

    @JsonCreator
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

    @JsonValue
    public String getValue() {
        return value;
    }
}
