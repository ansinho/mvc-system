package com.anderson.mvc_system.modules.shared.dto;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;

public record PageRequestDTO(
                Integer page,
                Integer size,
                String sort,
                String direction) {

        public Pageable toPageable() {
                int pageNumber = page != null ? page : 0;
                int pageSize = size != null ? size : 10;

                if (sort == null || sort.isBlank()) {
                        return PageRequest.of(pageNumber, pageSize);
                }

                Sort.Direction dir = "desc".equalsIgnoreCase(direction)
                                ? Sort.Direction.DESC
                                : Sort.Direction.ASC;

                return PageRequest.of(
                                pageNumber,
                                pageSize,
                                Sort.by(dir, sort));
        }
}
