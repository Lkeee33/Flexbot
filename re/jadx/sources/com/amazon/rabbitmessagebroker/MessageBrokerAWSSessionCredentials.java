package com.amazon.rabbitmessagebroker;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.auth.AWSSessionCredentials;

/* JADX INFO: loaded from: classes17.dex */
final class MessageBrokerAWSSessionCredentials implements AWSSessionCredentials {
    private final String awsAccessKeyId;
    private final String awsSecretKey;
    private final String sessionToken;

    public static class MessageBrokerAWSSessionCredentialsBuilder {
        private String awsAccessKeyId;
        private String awsSecretKey;
        private String sessionToken;

        public MessageBrokerAWSSessionCredentialsBuilder awsAccessKeyId(String str) {
            this.awsAccessKeyId = str;
            return this;
        }

        public MessageBrokerAWSSessionCredentialsBuilder awsSecretKey(String str) {
            this.awsSecretKey = str;
            return this;
        }

        public MessageBrokerAWSSessionCredentials build() {
            return new MessageBrokerAWSSessionCredentials(this.sessionToken, this.awsAccessKeyId, this.awsSecretKey);
        }

        public MessageBrokerAWSSessionCredentialsBuilder sessionToken(String str) {
            this.sessionToken = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MessageBrokerAWSSessionCredentials.MessageBrokerAWSSessionCredentialsBuilder(sessionToken=");
            sb.append(this.sessionToken);
            sb.append(", awsAccessKeyId=");
            sb.append(this.awsAccessKeyId);
            sb.append(", awsSecretKey=");
            return G$$ExternalSyntheticOutline0.m(sb, this.awsSecretKey, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public MessageBrokerAWSSessionCredentials(String str, String str2, String str3) {
        this.sessionToken = str;
        this.awsAccessKeyId = str2;
        this.awsSecretKey = str3;
    }

    public static MessageBrokerAWSSessionCredentialsBuilder builder() {
        return new MessageBrokerAWSSessionCredentialsBuilder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessageBrokerAWSSessionCredentials)) {
            return false;
        }
        MessageBrokerAWSSessionCredentials messageBrokerAWSSessionCredentials = (MessageBrokerAWSSessionCredentials) obj;
        String sessionToken = getSessionToken();
        String sessionToken2 = messageBrokerAWSSessionCredentials.getSessionToken();
        if (sessionToken != null ? !sessionToken.equals(sessionToken2) : sessionToken2 != null) {
            return false;
        }
        String aWSAccessKeyId = getAWSAccessKeyId();
        String aWSAccessKeyId2 = messageBrokerAWSSessionCredentials.getAWSAccessKeyId();
        if (aWSAccessKeyId != null ? !aWSAccessKeyId.equals(aWSAccessKeyId2) : aWSAccessKeyId2 != null) {
            return false;
        }
        String aWSSecretKey = getAWSSecretKey();
        String aWSSecretKey2 = messageBrokerAWSSessionCredentials.getAWSSecretKey();
        return aWSSecretKey != null ? aWSSecretKey.equals(aWSSecretKey2) : aWSSecretKey2 == null;
    }

    @Override // com.amazonaws.auth.AWSCredentials
    public String getAWSAccessKeyId() {
        return this.awsAccessKeyId;
    }

    @Override // com.amazonaws.auth.AWSCredentials
    public String getAWSSecretKey() {
        return this.awsSecretKey;
    }

    @Override // com.amazonaws.auth.AWSSessionCredentials
    public String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        String sessionToken = getSessionToken();
        int iHashCode = sessionToken == null ? 43 : sessionToken.hashCode();
        String aWSAccessKeyId = getAWSAccessKeyId();
        int i2 = (iHashCode + 59) * 59;
        int iHashCode2 = aWSAccessKeyId == null ? 43 : aWSAccessKeyId.hashCode();
        String aWSSecretKey = getAWSSecretKey();
        return ((i2 + iHashCode2) * 59) + (aWSSecretKey != null ? aWSSecretKey.hashCode() : 43);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MessageBrokerAWSSessionCredentials(sessionToken=");
        sb.append(getSessionToken());
        sb.append(", awsAccessKeyId=");
        sb.append(getAWSAccessKeyId());
        sb.append(", awsSecretKey=");
        return G$$ExternalSyntheticOutline0.m(sb, getAWSSecretKey(), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
