package io.github.rlagnlfo1004.httpcaller;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@AutoConfiguration
@EnableConfigurationProperties(HttpCallerProperties.class)
@ConditionalOnProperty(prefix = "platform.http-caller", name = "enabled", havingValue = "true", matchIfMissing = true)
public class HttpCallerAutoConfiguration {
}
