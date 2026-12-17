package com.algaworks.algashop.product.catalog.infrastructure.persistence.dataload;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties("algashop.data-load")
@Getter
public class DataLoadProperties {

    @NotNull
    private Boolean enabled;

    @NotNull
    private Boolean autoDrop;

    @Valid
    private List<DataLoadSources> sources;

    @Data
    public static class DataLoadSources {

        @NotBlank
        private String location;

        @NotBlank
        private String collection;

    }
}
