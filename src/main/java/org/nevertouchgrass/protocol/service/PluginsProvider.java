package org.nevertouchgrass.protocol.service;

import lombok.RequiredArgsConstructor;
import org.nevertouchgrass.protocol.service.settings.PathService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PluginsProvider {
    private final PathService pathService;


}
