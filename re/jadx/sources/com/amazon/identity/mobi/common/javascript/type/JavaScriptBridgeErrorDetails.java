package com.amazon.identity.mobi.common.javascript.type;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.identity.mobi.common.utils.json.JSONUtils;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes24.dex */
public class JavaScriptBridgeErrorDetails {
    private String mMapErrorMessage;
    private String mPlatformExceptionMessage;

    public static class JavaScriptBridgeErrorDetailsBuilder {
        private String mapErrorMessage;
        private String platformExceptionMessage;

        public JavaScriptBridgeErrorDetails build() {
            return new JavaScriptBridgeErrorDetails(this.platformExceptionMessage, this.mapErrorMessage);
        }

        public JavaScriptBridgeErrorDetailsBuilder mapErrorMessage(String str) {
            this.mapErrorMessage = str;
            return this;
        }

        public JavaScriptBridgeErrorDetailsBuilder platformExceptionMessage(String str) {
            this.platformExceptionMessage = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("JavaScriptBridgeErrorDetails.JavaScriptBridgeErrorDetailsBuilder(platformExceptionMessage=");
            sb.append(this.platformExceptionMessage);
            sb.append(", mapErrorMessage=");
            return G$$ExternalSyntheticOutline0.m(sb, this.mapErrorMessage, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public JavaScriptBridgeErrorDetails(String str, String str2) {
        this.mPlatformExceptionMessage = str;
        this.mMapErrorMessage = str2;
    }

    public static JavaScriptBridgeErrorDetailsBuilder builder() {
        return new JavaScriptBridgeErrorDetailsBuilder();
    }

    public String getMapErrorMessage() {
        return this.mMapErrorMessage;
    }

    public String getPlatformExceptionMessage() {
        return this.mPlatformExceptionMessage;
    }

    public String toString() {
        return JSONUtils.serializeObjectToJson(this);
    }
}
