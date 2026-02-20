package org.nevertouchgrass.protocol.constants.action;

import org.nevertouchgrass.protocol.model.Project;

public record DeleteProjectAction(
        Project project
) implements IAction {
}
