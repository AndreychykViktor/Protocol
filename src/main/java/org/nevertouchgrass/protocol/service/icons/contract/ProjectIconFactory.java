package org.nevertouchgrass.protocol.service.icons.contract;

import javafx.scene.layout.StackPane;

public interface ProjectIconFactory {
    StackPane configure();

    String getProjectType();
}
