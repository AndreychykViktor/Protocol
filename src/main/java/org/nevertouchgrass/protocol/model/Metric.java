package org.nevertouchgrass.protocol.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Metric {
    private double cpuUsage;
    private double memoryUsage;
    private LocalDateTime timeStamp;
}
