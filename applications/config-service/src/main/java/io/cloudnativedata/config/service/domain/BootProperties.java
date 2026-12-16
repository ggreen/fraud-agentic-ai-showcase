package io.cloudnativedata.config.service.domain;

import lombok.Builder;

@Builder
public record BootProperties(String fileName, String properties) {
}
