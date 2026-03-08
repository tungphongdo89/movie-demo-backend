package com.tunght.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class Datawrapper<T> {
    private List<T> dataList;
    private Long totalElements;
    private Integer totalPages;
}
