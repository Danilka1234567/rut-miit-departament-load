package project.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

public record Hours(
    int lecture,
    int practice,
    int lab,
    int total
){
}