package br.com.gmarqueszx.photovoltaicmanager.api.handler;

import lombok.Getter;

@Getter
public enum ProblemType {
    ENTITY_NOT_FOUND("entity-not-found", "Entity not found."),
    ENTITY_IN_USE("entity-in-use", "Entity in use"),
    BUSINESS_LOGIC("business_logic", "Business logic fail");

    private String title;
    private String uri;

    ProblemType(String path, String title) {
        this.uri = "https://gmarqueszx.space/" + path;
        this.title = title;
    }
}
