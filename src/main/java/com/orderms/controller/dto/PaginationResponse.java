package com.orderms.controller.dto;

import org.springframework.data.domain.Page;

public record PaginationResponse(Integer pages,
                                 Integer pageSize,
                                 Long totalElements,
                                 Integer totalPages) {

    public static PaginationResponse fromPage(Page<?> page) { // O <?> permite qualquer tipo de Page
        return new PaginationResponse(
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }
    }

