package org.example.employee_management.Converter;

import java.util.List;

public abstract class AbstractConverter<DTO , ENTITY> {
    public abstract DTO toDto(ENTITY entity);

    public abstract List<DTO> toDtoList(List<ENTITY> entity);

    public abstract ENTITY toEntity(DTO dto);
}
