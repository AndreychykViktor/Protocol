package org.nevertouchgrass.protocol.service.icons;

import javafx.scene.layout.StackPane;
import lombok.Setter;
import org.nevertouchgrass.protocol.service.FxmlProvider;
import org.nevertouchgrass.protocol.service.icons.contract.AbstractIconFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CommandProjectIconFactory extends AbstractIconFactory {
    @Setter(onMethod_ = @Autowired)
    private FxmlProvider fxmlProvider;

    public CommandProjectIconFactory() {
        super("command");
    }

    @Override
    public StackPane configure() {
        return (StackPane) fxmlProvider.getIcon("consoleConfig");
    }
}
