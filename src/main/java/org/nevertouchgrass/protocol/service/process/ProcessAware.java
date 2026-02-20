package org.nevertouchgrass.protocol.service.process;

import org.nevertouchgrass.protocol.util.ProcessWrapper;

@FunctionalInterface
public interface ProcessAware {
    void onProcessKill(ProcessWrapper process);
}
