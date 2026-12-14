package com.amazon.rabbitmessagebroker.configurator.model;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes17.dex */
public class UserDeviceConfiguration {
    private String clientId;
    private String endpoint;
    private String largeMessagesBucketName;
    private String largeMessagesPublishPrefix;
    private String largeMessagesSubscribePrefix;
    private String publishTopicPrefix;
    private List<String> startupTopicFilters;
    private List<String> topicFilters;

    public static class UserDeviceConfigurationBuilder {
        private String clientId;
        private String endpoint;
        private String largeMessagesBucketName;
        private String largeMessagesPublishPrefix;
        private String largeMessagesSubscribePrefix;
        private String publishTopicPrefix;
        private List<String> startupTopicFilters;
        private List<String> topicFilters;

        public UserDeviceConfiguration build() {
            return new UserDeviceConfiguration(this.clientId, this.topicFilters, this.startupTopicFilters, this.endpoint, this.publishTopicPrefix, this.largeMessagesBucketName, this.largeMessagesPublishPrefix, this.largeMessagesSubscribePrefix);
        }

        public UserDeviceConfigurationBuilder clientId(String str) {
            this.clientId = str;
            return this;
        }

        public UserDeviceConfigurationBuilder endpoint(String str) {
            this.endpoint = str;
            return this;
        }

        public UserDeviceConfigurationBuilder largeMessagesBucketName(String str) {
            this.largeMessagesBucketName = str;
            return this;
        }

        public UserDeviceConfigurationBuilder largeMessagesPublishPrefix(String str) {
            this.largeMessagesPublishPrefix = str;
            return this;
        }

        public UserDeviceConfigurationBuilder largeMessagesSubscribePrefix(String str) {
            this.largeMessagesSubscribePrefix = str;
            return this;
        }

        public UserDeviceConfigurationBuilder publishTopicPrefix(String str) {
            this.publishTopicPrefix = str;
            return this;
        }

        public UserDeviceConfigurationBuilder startupTopicFilters(List<String> list) {
            this.startupTopicFilters = list;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("UserDeviceConfiguration.UserDeviceConfigurationBuilder(clientId=");
            sb.append(this.clientId);
            sb.append(", topicFilters=");
            sb.append(this.topicFilters);
            sb.append(", startupTopicFilters=");
            sb.append(this.startupTopicFilters);
            sb.append(", endpoint=");
            sb.append(this.endpoint);
            sb.append(", publishTopicPrefix=");
            sb.append(this.publishTopicPrefix);
            sb.append(", largeMessagesBucketName=");
            sb.append(this.largeMessagesBucketName);
            sb.append(", largeMessagesPublishPrefix=");
            sb.append(this.largeMessagesPublishPrefix);
            sb.append(", largeMessagesSubscribePrefix=");
            return G$$ExternalSyntheticOutline0.m(sb, this.largeMessagesSubscribePrefix, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public UserDeviceConfigurationBuilder topicFilters(List<String> list) {
            this.topicFilters = list;
            return this;
        }
    }

    public UserDeviceConfiguration(String str, List<String> list, List<String> list2, String str2, String str3, String str4, String str5, String str6) {
        this.clientId = str;
        this.topicFilters = list;
        this.startupTopicFilters = list2;
        this.endpoint = str2;
        this.publishTopicPrefix = str3;
        this.largeMessagesBucketName = str4;
        this.largeMessagesPublishPrefix = str5;
        this.largeMessagesSubscribePrefix = str6;
    }

    public static UserDeviceConfigurationBuilder builder() {
        return new UserDeviceConfigurationBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof UserDeviceConfiguration;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserDeviceConfiguration)) {
            return false;
        }
        UserDeviceConfiguration userDeviceConfiguration = (UserDeviceConfiguration) obj;
        if (!userDeviceConfiguration.canEqual(this)) {
            return false;
        }
        String clientId = getClientId();
        String clientId2 = userDeviceConfiguration.getClientId();
        if (clientId != null ? !clientId.equals(clientId2) : clientId2 != null) {
            return false;
        }
        List<String> topicFilters = getTopicFilters();
        List<String> topicFilters2 = userDeviceConfiguration.getTopicFilters();
        if (topicFilters != null ? !topicFilters.equals(topicFilters2) : topicFilters2 != null) {
            return false;
        }
        List<String> startupTopicFilters = getStartupTopicFilters();
        List<String> startupTopicFilters2 = userDeviceConfiguration.getStartupTopicFilters();
        if (startupTopicFilters != null ? !startupTopicFilters.equals(startupTopicFilters2) : startupTopicFilters2 != null) {
            return false;
        }
        String endpoint = getEndpoint();
        String endpoint2 = userDeviceConfiguration.getEndpoint();
        if (endpoint != null ? !endpoint.equals(endpoint2) : endpoint2 != null) {
            return false;
        }
        String publishTopicPrefix = getPublishTopicPrefix();
        String publishTopicPrefix2 = userDeviceConfiguration.getPublishTopicPrefix();
        if (publishTopicPrefix != null ? !publishTopicPrefix.equals(publishTopicPrefix2) : publishTopicPrefix2 != null) {
            return false;
        }
        String largeMessagesBucketName = getLargeMessagesBucketName();
        String largeMessagesBucketName2 = userDeviceConfiguration.getLargeMessagesBucketName();
        if (largeMessagesBucketName != null ? !largeMessagesBucketName.equals(largeMessagesBucketName2) : largeMessagesBucketName2 != null) {
            return false;
        }
        String largeMessagesPublishPrefix = getLargeMessagesPublishPrefix();
        String largeMessagesPublishPrefix2 = userDeviceConfiguration.getLargeMessagesPublishPrefix();
        if (largeMessagesPublishPrefix != null ? !largeMessagesPublishPrefix.equals(largeMessagesPublishPrefix2) : largeMessagesPublishPrefix2 != null) {
            return false;
        }
        String largeMessagesSubscribePrefix = getLargeMessagesSubscribePrefix();
        String largeMessagesSubscribePrefix2 = userDeviceConfiguration.getLargeMessagesSubscribePrefix();
        return largeMessagesSubscribePrefix != null ? largeMessagesSubscribePrefix.equals(largeMessagesSubscribePrefix2) : largeMessagesSubscribePrefix2 == null;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public String getLargeMessagesBucketName() {
        return this.largeMessagesBucketName;
    }

    public String getLargeMessagesPublishPrefix() {
        return this.largeMessagesPublishPrefix;
    }

    public String getLargeMessagesSubscribePrefix() {
        return this.largeMessagesSubscribePrefix;
    }

    public String getPublishTopicPrefix() {
        return this.publishTopicPrefix;
    }

    public List<String> getStartupTopicFilters() {
        return this.startupTopicFilters;
    }

    public List<String> getTopicFilters() {
        return this.topicFilters;
    }

    public int hashCode() {
        String clientId = getClientId();
        int iHashCode = clientId == null ? 43 : clientId.hashCode();
        List<String> topicFilters = getTopicFilters();
        int iHashCode2 = ((iHashCode + 59) * 59) + (topicFilters == null ? 43 : topicFilters.hashCode());
        List<String> startupTopicFilters = getStartupTopicFilters();
        int iHashCode3 = (iHashCode2 * 59) + (startupTopicFilters == null ? 43 : startupTopicFilters.hashCode());
        String endpoint = getEndpoint();
        int iHashCode4 = (iHashCode3 * 59) + (endpoint == null ? 43 : endpoint.hashCode());
        String publishTopicPrefix = getPublishTopicPrefix();
        int iHashCode5 = (iHashCode4 * 59) + (publishTopicPrefix == null ? 43 : publishTopicPrefix.hashCode());
        String largeMessagesBucketName = getLargeMessagesBucketName();
        int iHashCode6 = (iHashCode5 * 59) + (largeMessagesBucketName == null ? 43 : largeMessagesBucketName.hashCode());
        String largeMessagesPublishPrefix = getLargeMessagesPublishPrefix();
        int i2 = iHashCode6 * 59;
        int iHashCode7 = largeMessagesPublishPrefix == null ? 43 : largeMessagesPublishPrefix.hashCode();
        String largeMessagesSubscribePrefix = getLargeMessagesSubscribePrefix();
        return ((i2 + iHashCode7) * 59) + (largeMessagesSubscribePrefix != null ? largeMessagesSubscribePrefix.hashCode() : 43);
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setEndpoint(String str) {
        this.endpoint = str;
    }

    public void setLargeMessagesBucketName(String str) {
        this.largeMessagesBucketName = str;
    }

    public void setLargeMessagesPublishPrefix(String str) {
        this.largeMessagesPublishPrefix = str;
    }

    public void setLargeMessagesSubscribePrefix(String str) {
        this.largeMessagesSubscribePrefix = str;
    }

    public void setPublishTopicPrefix(String str) {
        this.publishTopicPrefix = str;
    }

    public void setStartupTopicFilters(List<String> list) {
        this.startupTopicFilters = list;
    }

    public void setTopicFilters(List<String> list) {
        this.topicFilters = list;
    }

    public String toString() {
        return "UserDeviceConfiguration(clientId=" + getClientId() + ", topicFilters=" + getTopicFilters() + ", startupTopicFilters=" + getStartupTopicFilters() + ", endpoint=" + getEndpoint() + ", publishTopicPrefix=" + getPublishTopicPrefix() + ", largeMessagesBucketName=" + getLargeMessagesBucketName() + ", largeMessagesPublishPrefix=" + getLargeMessagesPublishPrefix() + ", largeMessagesSubscribePrefix=" + getLargeMessagesSubscribePrefix() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
