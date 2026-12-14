package com.amazon.client.metrics.common.clickstream.internal.fireos;

import com.amazon.client.metrics.clickstream.EventBasedUsageInfo;
import com.amazon.client.metrics.common.DataPoint;
import com.amazon.client.metrics.common.clickstream.ClickStreamInfo;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public class FireOSEventBasedUsageInfo implements ClickStreamInfo {
    private final EventBasedUsageInfo mDelegateEventBasedUsageInfo;

    public FireOSEventBasedUsageInfo(EventBasedUsageInfo eventBasedUsageInfo) {
        if (eventBasedUsageInfo == null) {
            throw new NullPointerException("Delegate FirstParty EventBasedUsageInfo may not be null");
        }
        this.mDelegateEventBasedUsageInfo = eventBasedUsageInfo;
    }

    public FireOSEventBasedUsageInfo(String str, String str2, com.amazon.client.metrics.common.clickstream.EventBasedUsageInfo.ACTION action, String str3, Map<String, String> map) {
        this.mDelegateEventBasedUsageInfo = null;
    }

    @Override // com.amazon.client.metrics.common.clickstream.ClickStreamInfo
    public List<DataPoint> getDataPoints() {
        return null;
    }

    public EventBasedUsageInfo getDelegateEventBasedUsageInfo() {
        return this.mDelegateEventBasedUsageInfo;
    }
}
