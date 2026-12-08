package io.github.rlagnlfo1004.httpcaller;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "platform.http-caller")
public class HttpCallerProperties {

    /** 이 스타터의 자동 설정을 켤지 정한다. */
    private boolean enabled = true;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
