package com.amazon.identity.mobi.common.ui;

import a.C0742g$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes24.dex */
public final class UIMetrics {
    public static final String DROP_MESSAGE_FROM_QUEUE_HEAD = "MAP_DROP_MESSAGE_FROM_QUEUE_HEAD";
    public static final String DROP_MESSAGE_FROM_QUEUE_TAIL = "MAP_DROP_MESSAGE_FROM_QUEUE_TAIL";

    private UIMetrics() {
    }

    public static String buildMetricForUiTask(String str, UITask... uITaskArr) {
        if (uITaskArr == null) {
            return str;
        }
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, ":");
        int i2 = 0;
        for (UITask uITask : uITaskArr) {
            sbM.append(uITask.getEntryPoint());
            if (i2 < uITaskArr.length - 1) {
                sbM.append(":");
            }
            i2++;
        }
        return sbM.toString();
    }
}
