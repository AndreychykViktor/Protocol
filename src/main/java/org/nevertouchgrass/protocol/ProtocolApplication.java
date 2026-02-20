package org.nevertouchgrass.protocol;

import lombok.SneakyThrows;
import org.nevertouchgrass.protocol.listener.JavaFxRuntimeInitializer;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.scheduling.annotation.EnableAsync;


/**
 * Basic spring boot class
 */
@SpringBootApplication
@EnableAsync
public class ProtocolApplication {
    @SneakyThrows
    public static void main(String[] args) {
        var appBuilder = new SpringApplicationBuilder(ProtocolApplication.class);
        appBuilder.headless(false);
        var app = appBuilder.build();
        app.addListeners(new JavaFxRuntimeInitializer());
        app.run(args);
    }
}

