package com.amazon.switchyard.sdk.core.device;

import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public interface SwitchYardAttributes {
    Map<String, String> getCustomDeviceAttributes();

    Map<String, String> getGroupingAttributes();

    String getPrettyAppVersion();
}
