package br.com.gmarqueszx.photovoltaicmanager.api.handler;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Builder;
import lombok.Getter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@Builder
public class Problem {
    private String title;
    private Integer statusCode;
    private String type;
    private String detail;
}
