package project.model.vo;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.EqualsAndHashCode;

import java.util.regex.Pattern;

@EqualsAndHashCode(callSuper = true)
public class Semester extends BaseVo{

    private final static Pattern pattern = Pattern.compile("^\\d{4}-[12]$");

    @JsonCreator
    public Semester(String value) {
        super(value);
    }

    @Override
    protected boolean isValid(String value) {
        return value == null || pattern.matcher(value).matches();
    }

    @Override
    public String getValue() {
        if (value == null) {

            java.time.LocalDate now = java.time.LocalDate.now();
            int year = now.getYear();
            int month = now.getMonthValue();

            int semesterNumber = (month <= 6) ? 1 : 2;

            value =  year + "-" + semesterNumber;
            return value;
        }

        return super.getValue();
    }
}
