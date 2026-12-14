package com.callstack.repack;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.switchyard.sdk.core.metrics.MetricsKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ScriptLoadingError.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/callstack/repack/ScriptLoadingError;", "", EzetapConstants.CODE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "UnsupportedScheme", "NetworkFailure", MetricsKeys.COUNTER_REQUEST_FAILURE, "ScriptEvalFailure", "ScriptInvalidationFailure", "ScriptCachingFailure", "ScriptSignatureVerificationFailure", "callstack_repack_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ScriptLoadingError {
    UnsupportedScheme("UnsupportedScheme"),
    NetworkFailure("NetworkFailure"),
    RequestFailure(MetricsKeys.COUNTER_REQUEST_FAILURE),
    ScriptEvalFailure("ScriptEvalFailure"),
    ScriptInvalidationFailure("ScriptInvalidationFailure"),
    ScriptCachingFailure("ScriptCachingFailure"),
    ScriptSignatureVerificationFailure("ScriptSignatureVerificationFailure");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String code;

    ScriptLoadingError(String str) {
        this.code = str;
    }

    public static EnumEntries<ScriptLoadingError> getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }
}
