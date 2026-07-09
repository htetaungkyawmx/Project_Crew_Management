package com.gws.project_crew_management.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface BaseService<T, ID, RQ, RS> {
    RS create(RQ request);
    RS update(ID id, RQ request);
    void delete(ID id);
    RS getById(ID id);
    Page<RS> getAll(Pageable pageable);
}