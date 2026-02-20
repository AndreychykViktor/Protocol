package org.nevertouchgrass.protocol.service;

import javafx.application.Preloader;
import javafx.stage.Stage;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

@Service
public class ProtocolPreLoader extends Preloader {
    @Override
    @SneakyThrows
    public void start(Stage primaryStage) {
        com.sun.glass.ui.Application.GetApplication().setName("Protocol");
    }
}
