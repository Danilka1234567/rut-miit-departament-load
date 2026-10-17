package project.model.vo.converters;


import jakarta.persistence.AttributeConverter;
import project.model.vo.BaseVo;

import java.util.function.Function;

public abstract class BaseConverter<T extends BaseVo> implements AttributeConverter<T, String> {

    protected abstract Function<String, T> getFactory();

    @Override
    public String convertToDatabaseColumn(T t) {
        return t == null ? null : t.getValue();
    }

    @Override
    public T convertToEntityAttribute(String s) {
        return s == null ? null : getFactory().apply(s);
    }
}
