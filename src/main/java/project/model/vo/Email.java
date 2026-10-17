package project.model.vo;

public class Email extends BaseVo{

    public Email(String value) {
        super(value);
    }

    @Override
    protected boolean isValid(String value) {
        return ! value.isBlank() && value.contains("@");
    }
}
