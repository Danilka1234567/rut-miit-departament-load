package project.model.vo;

public class Password extends BaseVo{

    public Password(String value) {
        super(value);
    }

    @Override
    protected boolean isValid(String value) {
        return ! value.isBlank() && value.length() > 6;
    }
}
