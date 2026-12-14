package com.amazon.client.metrics.common.clickstream;

import com.amazon.client.metrics.common.DataPoint;
import com.amazon.client.metrics.common.clickstream.internal.android.AndroidEventBasedUsageInfo;
import com.amazon.client.metrics.common.clickstream.internal.fireos.FireOSEventBasedUsageInfo;
import com.amazon.client.metrics.common.internal.util.DevicePlatformIdentifierUtil;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public class EventBasedUsageInfo implements ClickStreamInfo {
    private final ClickStreamInfo mDelegateEventBasedUsageClickStreamInfo;

    public enum ACTION {
        INTENTION,
        DISCOVERY,
        TRANSACTION,
        CONSUMPTION
    }

    public static class EventBasedUsageInfoBuilder {
        private ACTION mAction;
        private Map<String, String> mKeys;
        private String mPrefix;
        private String mSuffix;
        private String mType;

        public EventBasedUsageInfo build() {
            return new EventBasedUsageInfo(this.mPrefix, this.mSuffix, this.mAction, this.mType, this.mKeys);
        }

        public EventBasedUsageInfoBuilder withAction(ACTION action) {
            this.mAction = action;
            return this;
        }

        public EventBasedUsageInfoBuilder withKeys(Map<String, String> map) {
            this.mKeys = map;
            return this;
        }

        public EventBasedUsageInfoBuilder withPrefix(String str) {
            this.mPrefix = str;
            return this;
        }

        public EventBasedUsageInfoBuilder withSuffix(String str) {
            this.mSuffix = str;
            return this;
        }

        public EventBasedUsageInfoBuilder withType(String str) {
            this.mType = str;
            return this;
        }
    }

    public EventBasedUsageInfo(ClickStreamInfo clickStreamInfo) {
        if (clickStreamInfo == null) {
            throw new NullPointerException("Delegate EventBasedUsageInfo may not be null");
        }
        this.mDelegateEventBasedUsageClickStreamInfo = clickStreamInfo;
    }

    private EventBasedUsageInfo(String str, String str2, ACTION action, String str3, Map<String, String> map) {
        if (DevicePlatformIdentifierUtil.getInstance().isDevicePlatformFireOS()) {
            this.mDelegateEventBasedUsageClickStreamInfo = new FireOSEventBasedUsageInfo(str, str2, action, str3, map);
        } else {
            this.mDelegateEventBasedUsageClickStreamInfo = new AndroidEventBasedUsageInfo(str, str2, action, str3, map);
        }
    }

    @Override // com.amazon.client.metrics.common.clickstream.ClickStreamInfo
    public List<DataPoint> getDataPoints() {
        return this.mDelegateEventBasedUsageClickStreamInfo.getDataPoints();
    }

    public ClickStreamInfo getDelegateEventBasedUsageClickstreamInfo() {
        return this.mDelegateEventBasedUsageClickStreamInfo;
    }
}
