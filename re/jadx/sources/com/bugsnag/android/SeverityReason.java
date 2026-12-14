package com.bugsnag.android;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import com.amazon.rabbit.platform.MessageBusConstant;
import java.io.IOException;

/* JADX INFO: loaded from: classes27.dex */
public final class SeverityReason implements JsonStream.Streamable {
    static final String REASON_ANR = "anrError";
    static final String REASON_CALLBACK_SPECIFIED = "userCallbackSetSeverity";
    static final String REASON_HANDLED_ERROR = "handledError";
    static final String REASON_HANDLED_EXCEPTION = "handledException";
    static final String REASON_HTTP_ERROR = "httpError";
    static final String REASON_LOG = "log";
    static final String REASON_PROMISE_REJECTION = "unhandledPromiseRejection";
    static final String REASON_SIGNAL = "signal";
    static final String REASON_STRICT_MODE = "strictMode";
    static final String REASON_UNHANDLED_EXCEPTION = "unhandledException";
    static final String REASON_USER_SPECIFIED = "userSpecifiedSeverity";

    @Nullable
    public final String attributeKey;

    @Nullable
    public final String attributeValue;
    public final Severity currentSeverity;
    public final Severity defaultSeverity;
    public final boolean originalUnhandled;
    public final String severityReasonType;
    public final boolean unhandled;

    public SeverityReason(String str, Severity severity, boolean z2, boolean z3, @Nullable String str2, @Nullable String str3) {
        this.severityReasonType = str;
        this.unhandled = z2;
        this.originalUnhandled = z3;
        this.defaultSeverity = severity;
        this.currentSeverity = severity;
        this.attributeValue = str2;
        this.attributeKey = str3;
    }

    public static SeverityReason newInstance(String str) {
        return newInstance(str, null, null);
    }

    public static SeverityReason newInstance(String str, @Nullable Severity severity, @Nullable String str2) {
        if (str.equals(REASON_STRICT_MODE) && Intrinsics.isEmpty(str2)) {
            throw new IllegalArgumentException("No reason supplied for strictmode");
        }
        if (!str.equals(REASON_STRICT_MODE) && !str.equals(REASON_LOG) && !Intrinsics.isEmpty(str2)) {
            throw new IllegalArgumentException("attributeValue should not be supplied");
        }
        switch (str) {
            case "strictMode":
                return new SeverityReason(str, Severity.WARNING, true, true, str2, "violationType");
            case "userCallbackSetSeverity":
            case "userSpecifiedSeverity":
                return new SeverityReason(str, severity, false, false, null, null);
            case "unhandledException":
            case "signal":
            case "anrError":
            case "unhandledPromiseRejection":
                return new SeverityReason(str, Severity.ERROR, true, true, null, null);
            case "handledError":
            case "httpError":
            case "handledException":
                return new SeverityReason(str, Severity.WARNING, false, false, null, null);
            case "log":
                return new SeverityReason(str, severity, false, false, str2, "level");
            default:
                throw new IllegalArgumentException(MinervaWrapper$$ExternalSyntheticLambda3.m("Invalid argument for severityReason: '", str, '\''));
        }
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(@NonNull JsonStream jsonStream) throws IOException {
        String str;
        jsonStream.beginObject();
        jsonStream.name("type");
        jsonStream.value(this.defaultSeverity == this.currentSeverity ? this.severityReasonType : REASON_CALLBACK_SPECIFIED);
        jsonStream.name("unhandledOverridden");
        jsonStream.value(this.unhandled != this.originalUnhandled);
        String str2 = this.attributeKey;
        if (str2 != null && (str = this.attributeValue) != null) {
            jsonStream.name(MessageBusConstant.ATTRIBUTES);
            jsonStream.beginObject();
            jsonStream.name(str2);
            jsonStream.value(str);
            jsonStream.endObject();
        }
        jsonStream.endObject();
    }
}
