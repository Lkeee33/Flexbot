package com.amazon.rabbitmessagebroker;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.auth.AWSSessionCredentials;
import java.util.List;

/* JADX INFO: loaded from: classes17.dex */
final class MessageBrokerConfiguration {
    private final String clientId;
    private final Integer connectionStabilityTimeSeconds;
    private final AWSSessionCredentials credentials;
    private final long credentialsExpireAt;
    private final String endpoint;
    private final List<String> eventEmissionWhitelist;
    private final Integer keepAliveIntervalSeconds;
    private final Integer logLevel;
    private final Integer maxAutoReconnectAttempts;
    private final Integer maxReconnectRetryTimeSeconds;
    private final Integer minReconnectRetryTimeSeconds;
    private final String publishTopicPrefix;
    private final List<String> topicFilters;

    public static class MessageBrokerConfigurationBuilder {
        private String clientId;
        private Integer connectionStabilityTimeSeconds;
        private AWSSessionCredentials credentials;
        private long credentialsExpireAt;
        private String endpoint;
        private List<String> eventEmissionWhitelist;
        private Integer keepAliveIntervalSeconds;
        private Integer logLevel;
        private Integer maxAutoReconnectAttempts;
        private Integer maxReconnectRetryTimeSeconds;
        private Integer minReconnectRetryTimeSeconds;
        private String publishTopicPrefix;
        private List<String> topicFilters;

        public MessageBrokerConfiguration build() {
            return new MessageBrokerConfiguration(this.clientId, this.endpoint, this.publishTopicPrefix, this.topicFilters, this.minReconnectRetryTimeSeconds, this.maxReconnectRetryTimeSeconds, this.maxAutoReconnectAttempts, this.eventEmissionWhitelist, this.credentialsExpireAt, this.credentials, this.keepAliveIntervalSeconds, this.connectionStabilityTimeSeconds, this.logLevel);
        }

        public MessageBrokerConfigurationBuilder clientId(String str) {
            this.clientId = str;
            return this;
        }

        public MessageBrokerConfigurationBuilder connectionStabilityTimeSeconds(Integer num) {
            this.connectionStabilityTimeSeconds = num;
            return this;
        }

        public MessageBrokerConfigurationBuilder credentials(AWSSessionCredentials aWSSessionCredentials) {
            this.credentials = aWSSessionCredentials;
            return this;
        }

        public MessageBrokerConfigurationBuilder credentialsExpireAt(long j2) {
            this.credentialsExpireAt = j2;
            return this;
        }

        public MessageBrokerConfigurationBuilder endpoint(String str) {
            this.endpoint = str;
            return this;
        }

        public MessageBrokerConfigurationBuilder eventEmissionWhitelist(List<String> list) {
            this.eventEmissionWhitelist = list;
            return this;
        }

        public MessageBrokerConfigurationBuilder keepAliveIntervalSeconds(Integer num) {
            this.keepAliveIntervalSeconds = num;
            return this;
        }

        public MessageBrokerConfigurationBuilder logLevel(Integer num) {
            this.logLevel = num;
            return this;
        }

        public MessageBrokerConfigurationBuilder maxAutoReconnectAttempts(Integer num) {
            this.maxAutoReconnectAttempts = num;
            return this;
        }

        public MessageBrokerConfigurationBuilder maxReconnectRetryTimeSeconds(Integer num) {
            this.maxReconnectRetryTimeSeconds = num;
            return this;
        }

        public MessageBrokerConfigurationBuilder minReconnectRetryTimeSeconds(Integer num) {
            this.minReconnectRetryTimeSeconds = num;
            return this;
        }

        public MessageBrokerConfigurationBuilder publishTopicPrefix(String str) {
            this.publishTopicPrefix = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MessageBrokerConfiguration.MessageBrokerConfigurationBuilder(clientId=");
            sb.append(this.clientId);
            sb.append(", endpoint=");
            sb.append(this.endpoint);
            sb.append(", publishTopicPrefix=");
            sb.append(this.publishTopicPrefix);
            sb.append(", topicFilters=");
            sb.append(this.topicFilters);
            sb.append(", minReconnectRetryTimeSeconds=");
            sb.append(this.minReconnectRetryTimeSeconds);
            sb.append(", maxReconnectRetryTimeSeconds=");
            sb.append(this.maxReconnectRetryTimeSeconds);
            sb.append(", maxAutoReconnectAttempts=");
            sb.append(this.maxAutoReconnectAttempts);
            sb.append(", eventEmissionWhitelist=");
            sb.append(this.eventEmissionWhitelist);
            sb.append(", credentialsExpireAt=");
            sb.append(this.credentialsExpireAt);
            sb.append(", credentials=");
            sb.append(this.credentials);
            sb.append(", keepAliveIntervalSeconds=");
            sb.append(this.keepAliveIntervalSeconds);
            sb.append(", connectionStabilityTimeSeconds=");
            sb.append(this.connectionStabilityTimeSeconds);
            sb.append(", logLevel=");
            return Transition$$ExternalSyntheticLambda2.m(sb, this.logLevel, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public MessageBrokerConfigurationBuilder topicFilters(List<String> list) {
            this.topicFilters = list;
            return this;
        }
    }

    public MessageBrokerConfiguration(String str, String str2, String str3, List<String> list, Integer num, Integer num2, Integer num3, List<String> list2, long j2, AWSSessionCredentials aWSSessionCredentials, Integer num4, Integer num5, Integer num6) {
        this.clientId = str;
        this.endpoint = str2;
        this.publishTopicPrefix = str3;
        this.topicFilters = list;
        this.minReconnectRetryTimeSeconds = num;
        this.maxReconnectRetryTimeSeconds = num2;
        this.maxAutoReconnectAttempts = num3;
        this.eventEmissionWhitelist = list2;
        this.credentialsExpireAt = j2;
        this.credentials = aWSSessionCredentials;
        this.keepAliveIntervalSeconds = num4;
        this.connectionStabilityTimeSeconds = num5;
        this.logLevel = num6;
    }

    public static MessageBrokerConfigurationBuilder builder() {
        return new MessageBrokerConfigurationBuilder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessageBrokerConfiguration)) {
            return false;
        }
        MessageBrokerConfiguration messageBrokerConfiguration = (MessageBrokerConfiguration) obj;
        if (getCredentialsExpireAt() != messageBrokerConfiguration.getCredentialsExpireAt()) {
            return false;
        }
        Integer minReconnectRetryTimeSeconds = getMinReconnectRetryTimeSeconds();
        Integer minReconnectRetryTimeSeconds2 = messageBrokerConfiguration.getMinReconnectRetryTimeSeconds();
        if (minReconnectRetryTimeSeconds != null ? !minReconnectRetryTimeSeconds.equals(minReconnectRetryTimeSeconds2) : minReconnectRetryTimeSeconds2 != null) {
            return false;
        }
        Integer maxReconnectRetryTimeSeconds = getMaxReconnectRetryTimeSeconds();
        Integer maxReconnectRetryTimeSeconds2 = messageBrokerConfiguration.getMaxReconnectRetryTimeSeconds();
        if (maxReconnectRetryTimeSeconds != null ? !maxReconnectRetryTimeSeconds.equals(maxReconnectRetryTimeSeconds2) : maxReconnectRetryTimeSeconds2 != null) {
            return false;
        }
        Integer maxAutoReconnectAttempts = getMaxAutoReconnectAttempts();
        Integer maxAutoReconnectAttempts2 = messageBrokerConfiguration.getMaxAutoReconnectAttempts();
        if (maxAutoReconnectAttempts != null ? !maxAutoReconnectAttempts.equals(maxAutoReconnectAttempts2) : maxAutoReconnectAttempts2 != null) {
            return false;
        }
        Integer keepAliveIntervalSeconds = getKeepAliveIntervalSeconds();
        Integer keepAliveIntervalSeconds2 = messageBrokerConfiguration.getKeepAliveIntervalSeconds();
        if (keepAliveIntervalSeconds != null ? !keepAliveIntervalSeconds.equals(keepAliveIntervalSeconds2) : keepAliveIntervalSeconds2 != null) {
            return false;
        }
        Integer connectionStabilityTimeSeconds = getConnectionStabilityTimeSeconds();
        Integer connectionStabilityTimeSeconds2 = messageBrokerConfiguration.getConnectionStabilityTimeSeconds();
        if (connectionStabilityTimeSeconds != null ? !connectionStabilityTimeSeconds.equals(connectionStabilityTimeSeconds2) : connectionStabilityTimeSeconds2 != null) {
            return false;
        }
        Integer logLevel = getLogLevel();
        Integer logLevel2 = messageBrokerConfiguration.getLogLevel();
        if (logLevel != null ? !logLevel.equals(logLevel2) : logLevel2 != null) {
            return false;
        }
        String clientId = getClientId();
        String clientId2 = messageBrokerConfiguration.getClientId();
        if (clientId != null ? !clientId.equals(clientId2) : clientId2 != null) {
            return false;
        }
        String endpoint = getEndpoint();
        String endpoint2 = messageBrokerConfiguration.getEndpoint();
        if (endpoint != null ? !endpoint.equals(endpoint2) : endpoint2 != null) {
            return false;
        }
        String publishTopicPrefix = getPublishTopicPrefix();
        String publishTopicPrefix2 = messageBrokerConfiguration.getPublishTopicPrefix();
        if (publishTopicPrefix != null ? !publishTopicPrefix.equals(publishTopicPrefix2) : publishTopicPrefix2 != null) {
            return false;
        }
        List<String> topicFilters = getTopicFilters();
        List<String> topicFilters2 = messageBrokerConfiguration.getTopicFilters();
        if (topicFilters != null ? !topicFilters.equals(topicFilters2) : topicFilters2 != null) {
            return false;
        }
        List<String> eventEmissionWhitelist = getEventEmissionWhitelist();
        List<String> eventEmissionWhitelist2 = messageBrokerConfiguration.getEventEmissionWhitelist();
        if (eventEmissionWhitelist != null ? !eventEmissionWhitelist.equals(eventEmissionWhitelist2) : eventEmissionWhitelist2 != null) {
            return false;
        }
        AWSSessionCredentials credentials = getCredentials();
        AWSSessionCredentials credentials2 = messageBrokerConfiguration.getCredentials();
        return credentials != null ? credentials.equals(credentials2) : credentials2 == null;
    }

    public String getClientId() {
        return this.clientId;
    }

    public Integer getConnectionStabilityTimeSeconds() {
        return this.connectionStabilityTimeSeconds;
    }

    public AWSSessionCredentials getCredentials() {
        return this.credentials;
    }

    public long getCredentialsExpireAt() {
        return this.credentialsExpireAt;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public List<String> getEventEmissionWhitelist() {
        return this.eventEmissionWhitelist;
    }

    public Integer getKeepAliveIntervalSeconds() {
        return this.keepAliveIntervalSeconds;
    }

    public Integer getLogLevel() {
        return this.logLevel;
    }

    public Integer getMaxAutoReconnectAttempts() {
        return this.maxAutoReconnectAttempts;
    }

    public Integer getMaxReconnectRetryTimeSeconds() {
        return this.maxReconnectRetryTimeSeconds;
    }

    public Integer getMinReconnectRetryTimeSeconds() {
        return this.minReconnectRetryTimeSeconds;
    }

    public String getPublishTopicPrefix() {
        return this.publishTopicPrefix;
    }

    public List<String> getTopicFilters() {
        return this.topicFilters;
    }

    public int hashCode() {
        long credentialsExpireAt = getCredentialsExpireAt();
        Integer minReconnectRetryTimeSeconds = getMinReconnectRetryTimeSeconds();
        int iHashCode = ((((int) (credentialsExpireAt ^ (credentialsExpireAt >>> 32))) + 59) * 59) + (minReconnectRetryTimeSeconds == null ? 43 : minReconnectRetryTimeSeconds.hashCode());
        Integer maxReconnectRetryTimeSeconds = getMaxReconnectRetryTimeSeconds();
        int iHashCode2 = (iHashCode * 59) + (maxReconnectRetryTimeSeconds == null ? 43 : maxReconnectRetryTimeSeconds.hashCode());
        Integer maxAutoReconnectAttempts = getMaxAutoReconnectAttempts();
        int iHashCode3 = (iHashCode2 * 59) + (maxAutoReconnectAttempts == null ? 43 : maxAutoReconnectAttempts.hashCode());
        Integer keepAliveIntervalSeconds = getKeepAliveIntervalSeconds();
        int iHashCode4 = (iHashCode3 * 59) + (keepAliveIntervalSeconds == null ? 43 : keepAliveIntervalSeconds.hashCode());
        Integer connectionStabilityTimeSeconds = getConnectionStabilityTimeSeconds();
        int iHashCode5 = (iHashCode4 * 59) + (connectionStabilityTimeSeconds == null ? 43 : connectionStabilityTimeSeconds.hashCode());
        Integer logLevel = getLogLevel();
        int iHashCode6 = (iHashCode5 * 59) + (logLevel == null ? 43 : logLevel.hashCode());
        String clientId = getClientId();
        int iHashCode7 = (iHashCode6 * 59) + (clientId == null ? 43 : clientId.hashCode());
        String endpoint = getEndpoint();
        int iHashCode8 = (iHashCode7 * 59) + (endpoint == null ? 43 : endpoint.hashCode());
        String publishTopicPrefix = getPublishTopicPrefix();
        int iHashCode9 = (iHashCode8 * 59) + (publishTopicPrefix == null ? 43 : publishTopicPrefix.hashCode());
        List<String> topicFilters = getTopicFilters();
        int iHashCode10 = (iHashCode9 * 59) + (topicFilters == null ? 43 : topicFilters.hashCode());
        List<String> eventEmissionWhitelist = getEventEmissionWhitelist();
        int i2 = iHashCode10 * 59;
        int iHashCode11 = eventEmissionWhitelist == null ? 43 : eventEmissionWhitelist.hashCode();
        AWSSessionCredentials credentials = getCredentials();
        return ((i2 + iHashCode11) * 59) + (credentials != null ? credentials.hashCode() : 43);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MessageBrokerConfiguration(clientId=");
        sb.append(getClientId());
        sb.append(", endpoint=");
        sb.append(getEndpoint());
        sb.append(", publishTopicPrefix=");
        sb.append(getPublishTopicPrefix());
        sb.append(", topicFilters=");
        sb.append(getTopicFilters());
        sb.append(", minReconnectRetryTimeSeconds=");
        sb.append(getMinReconnectRetryTimeSeconds());
        sb.append(", maxReconnectRetryTimeSeconds=");
        sb.append(getMaxReconnectRetryTimeSeconds());
        sb.append(", maxAutoReconnectAttempts=");
        sb.append(getMaxAutoReconnectAttempts());
        sb.append(", eventEmissionWhitelist=");
        sb.append(getEventEmissionWhitelist());
        sb.append(", credentialsExpireAt=");
        sb.append(getCredentialsExpireAt());
        sb.append(", credentials=");
        sb.append(getCredentials());
        sb.append(", keepAliveIntervalSeconds=");
        sb.append(getKeepAliveIntervalSeconds());
        sb.append(", connectionStabilityTimeSeconds=");
        sb.append(getConnectionStabilityTimeSeconds());
        sb.append(", logLevel=");
        return Transition$$ExternalSyntheticLambda2.m(sb, getLogLevel(), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
