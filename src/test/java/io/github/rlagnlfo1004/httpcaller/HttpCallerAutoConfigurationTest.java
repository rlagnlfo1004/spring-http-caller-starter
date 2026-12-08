package io.github.rlagnlfo1004.httpcaller;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

class HttpCallerAutoConfigurationTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(HttpCallerAutoConfiguration.class));

    @Test
    void 기본값이면_자동_설정이_켜진다() {
        runner.run(context -> assertThat(context).hasSingleBean(HttpCallerAutoConfiguration.class));
    }

    @Test
    void enabled_가_false_면_자동_설정이_꺼진다() {
        runner.withPropertyValues("platform.http-caller.enabled=false")
                .run(context -> assertThat(context).doesNotHaveBean(HttpCallerAutoConfiguration.class));
    }
}
