package project.model.vo.converters;

import jakarta.persistence.Converter;
import project.model.vo.Semester;

import java.util.function.Function;

@Converter
public class SemesterConverter extends BaseConverter<Semester>{

    @Override
    protected Function<String, Semester> getFactory() {
        return Semester::new;
    }

}
