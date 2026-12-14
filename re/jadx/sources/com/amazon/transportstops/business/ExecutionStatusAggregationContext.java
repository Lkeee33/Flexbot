package com.amazon.transportstops.business;

/* JADX INFO: loaded from: classes18.dex */
public class ExecutionStatusAggregationContext {
    String executionStatus = null;
    boolean isDiverted = false;

    private String mergeExecutionStatus(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        if (str != null) {
            if ("BLOCKED".equals(str) || "BLOCKED".equals(str2)) {
                return (this.isDiverted && ("AVAILABLE".equals(str) || "AVAILABLE".equals(str2))) ? "AVAILABLE" : "BLOCKED";
            }
            if (!"CANCELLED".equals(str) && !"CANCELLED".equals(str2)) {
                if ("AVAILABLE".equals(str) || "AVAILABLE".equals(str2)) {
                    return "AVAILABLE";
                }
                return ("COMPLETED".equals(str) || "COMPLETED".equals(str2)) ? "COMPLETED" : "AVAILABLE";
            }
            if ("CANCELLED".equals(str) && "CANCELLED".equals(str2)) {
                return "CANCELLED";
            }
            if (!"CANCELLED".equals(str)) {
                return str;
            }
        }
        return str2;
    }

    public void add(String str, boolean z2) {
        this.isDiverted = z2;
        this.executionStatus = mergeExecutionStatus(this.executionStatus, str);
    }

    public String getExecutionStatus() {
        return this.executionStatus;
    }
}
