package com.amazon.rabbitmessagebroker;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.mobileconnectors.iot.AWSIotMqttNewMessageCallback;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;

/* JADX INFO: loaded from: classes17.dex */
final class TopicPrefixStrippingCallback implements AWSIotMqttNewMessageCallback {
    private final AWSIotMqttNewMessageCallback delegate;
    private final String topicPrefix;

    public static class TopicPrefixStrippingCallbackBuilder {
        private AWSIotMqttNewMessageCallback delegate;
        private String topicFilter;

        public TopicPrefixStrippingCallback build() {
            return new TopicPrefixStrippingCallback(this.delegate, this.topicFilter);
        }

        public TopicPrefixStrippingCallbackBuilder delegate(AWSIotMqttNewMessageCallback aWSIotMqttNewMessageCallback) {
            if (aWSIotMqttNewMessageCallback == null) {
                throw new NullPointerException("delegate is marked non-null but is null");
            }
            this.delegate = aWSIotMqttNewMessageCallback;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("TopicPrefixStrippingCallback.TopicPrefixStrippingCallbackBuilder(delegate=");
            sb.append(this.delegate);
            sb.append(", topicFilter=");
            return G$$ExternalSyntheticOutline0.m(sb, this.topicFilter, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public TopicPrefixStrippingCallbackBuilder topicFilter(String str) {
            if (str == null) {
                throw new NullPointerException("topicFilter is marked non-null but is null");
            }
            this.topicFilter = str;
            return this;
        }
    }

    public TopicPrefixStrippingCallback(AWSIotMqttNewMessageCallback aWSIotMqttNewMessageCallback, String str) {
        if (aWSIotMqttNewMessageCallback == null) {
            throw new NullPointerException("delegate is marked non-null but is null");
        }
        if (str == null) {
            throw new NullPointerException("topicFilter is marked non-null but is null");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Topic filter cannot be empty");
        }
        this.delegate = aWSIotMqttNewMessageCallback;
        this.topicPrefix = MetricSchema$$ExternalSyntheticOutline2.m(1, 0, str);
    }

    public static TopicPrefixStrippingCallbackBuilder builder() {
        return new TopicPrefixStrippingCallbackBuilder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TopicPrefixStrippingCallback)) {
            return false;
        }
        TopicPrefixStrippingCallback topicPrefixStrippingCallback = (TopicPrefixStrippingCallback) obj;
        AWSIotMqttNewMessageCallback delegate = getDelegate();
        AWSIotMqttNewMessageCallback delegate2 = topicPrefixStrippingCallback.getDelegate();
        if (delegate != null ? !delegate.equals(delegate2) : delegate2 != null) {
            return false;
        }
        String topicPrefix = getTopicPrefix();
        String topicPrefix2 = topicPrefixStrippingCallback.getTopicPrefix();
        return topicPrefix != null ? topicPrefix.equals(topicPrefix2) : topicPrefix2 == null;
    }

    public AWSIotMqttNewMessageCallback getDelegate() {
        return this.delegate;
    }

    public String getTopicPrefix() {
        return this.topicPrefix;
    }

    public int hashCode() {
        AWSIotMqttNewMessageCallback delegate = getDelegate();
        int iHashCode = delegate == null ? 43 : delegate.hashCode();
        String topicPrefix = getTopicPrefix();
        return ((iHashCode + 59) * 59) + (topicPrefix != null ? topicPrefix.hashCode() : 43);
    }

    @Override // com.amazonaws.mobileconnectors.iot.AWSIotMqttNewMessageCallback
    public void onMessageArrived(String str, byte[] bArr) {
        if (str.startsWith(this.topicPrefix)) {
            this.delegate.onMessageArrived(str.substring(this.topicPrefix.length()), bArr);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TopicPrefixStrippingCallback(delegate=");
        sb.append(getDelegate());
        sb.append(", topicPrefix=");
        return G$$ExternalSyntheticOutline0.m(sb, getTopicPrefix(), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
