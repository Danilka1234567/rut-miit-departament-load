package project.model.vo;


public class PasswordHash extends BaseVo {

    public PasswordHash(String value) {
        super(value);
    }

    @Override
    protected boolean isValid(String value) {
        return ! (value == null || value.length() != 60 || value.isBlank());
    }
}
