package com.amazon.rabbitmessagebroker;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes17.dex */
public final class ExpiredOrExpiringRefreshPolicy implements MessageBrokerConfigurationRefreshPolicy {
    private final long expiringIn;
    private final TimeUnit timeUnit;

    public static class ExpiredOrExpiringRefreshPolicyBuilder {
        private long expiringIn;
        private TimeUnit timeUnit;

        public ExpiredOrExpiringRefreshPolicy build() {
            return new ExpiredOrExpiringRefreshPolicy(this.expiringIn, this.timeUnit);
        }

        public ExpiredOrExpiringRefreshPolicyBuilder expiringIn(long j2) {
            this.expiringIn = j2;
            return this;
        }

        public ExpiredOrExpiringRefreshPolicyBuilder timeUnit(TimeUnit timeUnit) {
            this.timeUnit = timeUnit;
            return this;
        }

        public String toString() {
            return "ExpiredOrExpiringRefreshPolicy.ExpiredOrExpiringRefreshPolicyBuilder(expiringIn=" + this.expiringIn + ", timeUnit=" + this.timeUnit + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public ExpiredOrExpiringRefreshPolicy(long j2, TimeUnit timeUnit) {
        this.expiringIn = j2;
        this.timeUnit = timeUnit;
    }

    public static ExpiredOrExpiringRefreshPolicyBuilder builder() {
        return new ExpiredOrExpiringRefreshPolicyBuilder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExpiredOrExpiringRefreshPolicy)) {
            return false;
        }
        ExpiredOrExpiringRefreshPolicy expiredOrExpiringRefreshPolicy = (ExpiredOrExpiringRefreshPolicy) obj;
        if (getExpiringIn() != expiredOrExpiringRefreshPolicy.getExpiringIn()) {
            return false;
        }
        TimeUnit timeUnit = getTimeUnit();
        TimeUnit timeUnit2 = expiredOrExpiringRefreshPolicy.getTimeUnit();
        return timeUnit != null ? timeUnit.equals(timeUnit2) : timeUnit2 == null;
    }

    public long getExpiringIn() {
        return this.expiringIn;
    }

    public TimeUnit getTimeUnit() {
        return this.timeUnit;
    }

    public int hashCode() {
        long expiringIn = getExpiringIn();
        TimeUnit timeUnit = getTimeUnit();
        return ((((int) (expiringIn ^ (expiringIn >>> 32))) + 59) * 59) + (timeUnit == null ? 43 : timeUnit.hashCode());
    }

    @Override // com.amazon.rabbitmessagebroker.MessageBrokerConfigurationRefreshPolicy
    public boolean shouldRefresh(MessageBrokerConfiguration messageBrokerConfiguration) {
        if (messageBrokerConfiguration == null) {
            return true;
        }
        return System.currentTimeMillis() + TimeUnit.MILLISECONDS.convert(this.expiringIn, this.timeUnit) >= messageBrokerConfiguration.getCredentialsExpireAt();
    }

    public String toString() {
        return "ExpiredOrExpiringRefreshPolicy(expiringIn=" + getExpiringIn() + ", timeUnit=" + getTimeUnit() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
