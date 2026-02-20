package org.nevertouchgrass.protocol.javafxcontroller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.nevertouchgrass.protocol.annotation.Initialize;
import org.nevertouchgrass.protocol.annotation.StageComponent;
import org.nevertouchgrass.protocol.service.scaners.ProjectScannerService;
import org.springframework.beans.factory.annotation.Autowired;

@StageComponent
public class CancellingDropdownController {
    @FXML
    public Label cancelButton;
    @FXML
    public VBox root;

    private ProjectScannerService projectScannerService;

    @Autowired
    public void setProjectScannerService(ProjectScannerService projectScannerService) {
        this.projectScannerService = projectScannerService;
    }

    public void cancel() {
        projectScannerService.cancelScanning();
    }
    @Initialize
    public void init() {
        // For localization
    }
}
