package com.amazon.rabbitmessagebroker.auth;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes17.dex */
public final class AccessToken {
    private final String value;

    public static class AccessTokenBuilder {
        private String value;

        public AccessToken build() {
            return new AccessToken(this.value);
        }

        public String toString() {
            return G$$ExternalSyntheticOutline0.m(new StringBuilder("AccessToken.AccessTokenBuilder(value="), this.value, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public AccessTokenBuilder value(String str) {
            this.value = str;
            return this;
        }
    }

    public AccessToken(String str) {
        this.value = str;
    }

    public static AccessTokenBuilder builder() {
        return new AccessTokenBuilder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AccessToken)) {
            return false;
        }
        String value = getValue();
        String value2 = ((AccessToken) obj).getValue();
        return value != null ? value.equals(value2) : value2 == null;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        String value = getValue();
        return 59 + (value == null ? 43 : value.hashCode());
    }

    public String toString() {
        return "AccessToken(value=" + getValue() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
