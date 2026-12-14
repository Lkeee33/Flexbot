package com.amazon.client.metrics.common.clickstream.internal.fireos;

import com.amazon.client.metrics.clickstream.WeblabInfo;
import com.amazon.client.metrics.common.DataPoint;
import com.amazon.client.metrics.common.DataPointConverter;
import com.amazon.client.metrics.common.clickstream.ClickStreamInfo;
import java.util.List;

/* JADX INFO: loaded from: classes23.dex */
public class FireOSWeblabInfo implements ClickStreamInfo {
    private final WeblabInfo mDelegateFirstPartyWeblabInfo;

    public FireOSWeblabInfo(WeblabInfo weblabInfo) {
        if (weblabInfo == null) {
            throw new NullPointerException("Delegate FirstParty WeblabInfo may not be null");
        }
        this.mDelegateFirstPartyWeblabInfo = weblabInfo;
    }

    public FireOSWeblabInfo(String str, String str2) {
        this.mDelegateFirstPartyWeblabInfo = new WeblabInfo(str, str2);
    }

    @Override // com.amazon.client.metrics.common.clickstream.ClickStreamInfo
    public List<DataPoint> getDataPoints() {
        return DataPointConverter.convertFirstPartyToCommon((List<com.amazon.client.metrics.DataPoint>) this.mDelegateFirstPartyWeblabInfo.getDataPoints());
    }

    public WeblabInfo getDelegateWeblabInfo() {
        return this.mDelegateFirstPartyWeblabInfo;
    }
}
