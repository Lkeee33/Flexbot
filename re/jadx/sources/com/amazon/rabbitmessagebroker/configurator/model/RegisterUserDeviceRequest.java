package com.amazon.rabbitmessagebroker.configurator.model;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes17.dex */
public class RegisterUserDeviceRequest {
    private String appInstanceId;

    public static class RegisterUserDeviceRequestBuilder {
        private String appInstanceId;

        public RegisterUserDeviceRequestBuilder appInstanceId(String str) {
            this.appInstanceId = str;
            return this;
        }

        public RegisterUserDeviceRequest build() {
            return new RegisterUserDeviceRequest(this.appInstanceId);
        }

        public String toString() {
            return G$$ExternalSyntheticOutline0.m(new StringBuilder("RegisterUserDeviceRequest.RegisterUserDeviceRequestBuilder(appInstanceId="), this.appInstanceId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public RegisterUserDeviceRequest(String str) {
        this.appInstanceId = str;
    }

    public static RegisterUserDeviceRequestBuilder builder() {
        return new RegisterUserDeviceRequestBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof RegisterUserDeviceRequest;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RegisterUserDeviceRequest)) {
            return false;
        }
        RegisterUserDeviceRequest registerUserDeviceRequest = (RegisterUserDeviceRequest) obj;
        if (!registerUserDeviceRequest.canEqual(this)) {
            return false;
        }
        String appInstanceId = getAppInstanceId();
        String appInstanceId2 = registerUserDeviceRequest.getAppInstanceId();
        return appInstanceId != null ? appInstanceId.equals(appInstanceId2) : appInstanceId2 == null;
    }

    public String getAppInstanceId() {
        return this.appInstanceId;
    }

    public int hashCode() {
        String appInstanceId = getAppInstanceId();
        return 59 + (appInstanceId == null ? 43 : appInstanceId.hashCode());
    }

    public void setAppInstanceId(String str) {
        this.appInstanceId = str;
    }

    public String toString() {
        return "RegisterUserDeviceRequest(appInstanceId=" + getAppInstanceId() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
