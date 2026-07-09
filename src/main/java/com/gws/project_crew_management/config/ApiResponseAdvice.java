package com.gws.project_crew_management.config;

import com.gws.project_crew_management.dto.response.ApiResponse;
import com.gws.project_crew_management.dto.response.PageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.core.MethodParameter;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@RestControllerAdvice
public class ApiResponseAdvice implements ResponseBodyAdvice<Object> {

    @Autowired
    private MessageSource messageSource;

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body,
                                  MethodParameter returnType,
                                  MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request,
                                  ServerHttpResponse response) {

        if (body instanceof ApiResponse) {
            return body;
        }

        if (body == null) {
            return ApiResponse.builder()
                    .status(true)
                    .message(getMessage("success"))
                    .build();
        }

        if (body instanceof Page) {
            Page<?> page = (Page<?>) body;
            PageResponse<?> pageResponse = PageResponse.from(page);

            return ApiResponse.builder()
                    .status(true)
                    .message(getMessage("success"))
                    .data(pageResponse.getContent())
                    .totalCount(pageResponse.getTotalCount())
                    .lastPage(pageResponse.getLastPage())
                    .currentPage(pageResponse.getCurrentPage())
                    .pageSize(pageResponse.getPageSize())
                    .build();
        }

        return ApiResponse.builder()
                .status(true)
                .message(getMessage("success"))
                .data(body)
                .build();
    }

    private String getMessage(String code) {
        return messageSource.getMessage(code, null, code, LocaleContextHolder.getLocale());
    }
}