package com.dating.planet.dto;

import java.util.List;

public class PagedDatePlanResponseDto {
    private List<DatePlanResponseDto> content;
    private Long totalElements;
    private Integer totalPages;
    private Integer size;
    private Integer page;

    public PagedDatePlanResponseDto() {}

    public PagedDatePlanResponseDto(List<DatePlanResponseDto> content, Long totalElements, Integer totalPages, Integer size, Integer page) {
        this.content = content;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.size = size;
        this.page = page;
    }

    // getters and setters
    public List<DatePlanResponseDto> getContent() { return content; }
    public void setContent(List<DatePlanResponseDto> content) { this.content = content; }

    public Long getTotalElements() { return totalElements; }
    public void setTotalElements(Long totalElements) { this.totalElements = totalElements; }

    public Integer getTotalPages() { return totalPages; }
    public void setTotalPages(Integer totalPages) { this.totalPages = totalPages; }

    public Integer getSize() { return size; }
    public void setSize(Integer size) { this.size = size; }

    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }
}






