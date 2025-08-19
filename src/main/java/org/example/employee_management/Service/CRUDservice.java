package org.example.employee_management.Service;

import java.util.List;

public interface CRUDservice<DTO, ENTITY> {

    DTO save(DTO dto);

    DTO update(DTO dto);

    List<DTO> findAll();

    DTO saveById(DTO dto);
}
