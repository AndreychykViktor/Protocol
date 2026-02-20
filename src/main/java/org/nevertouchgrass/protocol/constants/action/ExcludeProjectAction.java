package org.nevertouchgrass.protocol.constants.action;

import org.nevertouchgrass.protocol.model.Project;

public record ExcludeProjectAction(
        Project project
) implements IAction {
}
