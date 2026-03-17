package com.curso.infra;

import com.curso.domains.enums.Estado;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class EstadoConverter implements AttributeConverter<Estado, Integer>{
    @Override
    public Integer convertToDatabaseColumn(Estado conservacao){
        return conservacao == null ? null : conservacao.getId();
    }

    @Override
    public Estado convertToEntityAttribute(Integer dbValue){
        return Estado.toEnum(dbValue);
    }
}