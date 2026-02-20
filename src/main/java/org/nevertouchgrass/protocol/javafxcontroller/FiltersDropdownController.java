package org.nevertouchgrass.protocol.javafxcontroller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.nevertouchgrass.protocol.annotation.StageComponent;

@StageComponent
public class FiltersDropdownController {

    @FXML
    public Label isStared;
    @FXML
    public Label isManuallyAdded;
}
