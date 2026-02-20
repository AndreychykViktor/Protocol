package org.nevertouchgrass.protocol.service;

import javafx.scene.Parent;
import org.nevertouchgrass.protocol.model.FxmlLoadedResource;

public interface FxmlProvider {
    <T> FxmlLoadedResource<T> getFxmlResource(String parentName);
    Parent getIcon(String parentName);
}
