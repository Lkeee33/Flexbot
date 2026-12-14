package com.withpersona.sdk2.inquiry.sna;

import com.citibox.devices.domain.models.FinishedReason;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SnaErrorType.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/withpersona/sdk2/inquiry/sna/SnaErrorType;", "", "key", "", "message", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getMessage", "IntegrationError", "InvalidCheckUrlError", "ParsingError", "UnknownError", "TimeoutError", "sna_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum SnaErrorType {
    IntegrationError("integration_error", "Silent Network Authentication implementation is not available. Please ensure sna-impl module is included."),
    InvalidCheckUrlError("invalid_check_url", "Silent Network Authentication check_url is missing or invalid."),
    ParsingError("parsing_error", null, 2, null),
    UnknownError(FinishedReason.UNKNOWN_ERROR, null, 2, null),
    TimeoutError("timeout_error", null, 2, null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String key;
    private final String message;

    SnaErrorType(String str, String str2) {
        this.key = str;
        this.message = str2;
    }

    /* synthetic */ SnaErrorType(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2);
    }

    public static EnumEntries<SnaErrorType> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getMessage() {
        return this.message;
    }
}
