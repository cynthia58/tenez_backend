package com.tenez.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@Getter
@Setter
@ConfigurationProperties(prefix = "tenez.cors")
public class CorsProperties {

    private List<String> allowedOrigins;
}
