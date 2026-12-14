package com.amazon.lmmaps.poisearch;

import com.amazon.minerva.client.thirdparty.transport.UploadResult;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.thirdpartylockers.model.hes.HesValidateErrorCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0001X\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/amazon/lmmaps/poisearch/PoiRequestFailure;", "", "errorType", "Lcom/amazon/lmmaps/poisearch/PoiRequestFailure$ErrorType;", "message", "", "cause", "<init>", "(Lcom/amazon/lmmaps/poisearch/PoiRequestFailure$ErrorType;Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorType", "()Lcom/amazon/lmmaps/poisearch/PoiRequestFailure$ErrorType;", "getMessage", "()Ljava/lang/String;", "getCause", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ErrorType", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PoiRequestFailure extends Throwable {
    private final Throwable cause;
    private final ErrorType errorType;
    private final String message;

    /* JADX INFO: compiled from: PoiSearchService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/lmmaps/poisearch/PoiRequestFailure$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "UNAUTHORIZED", HesValidateErrorCode.INVALID_PAYLOAD, UploadResult.SERVER_ERROR, "NO_RESULTS", "BAD_REQUEST", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ErrorType {
        NONE,
        UNAUTHORIZED,
        INVALID_PAYLOAD,
        SERVER_ERROR,
        NO_RESULTS,
        BAD_REQUEST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRequestFailure(ErrorType errorType, String str, Throwable th) {
        super(str, th);
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.errorType = errorType;
        this.message = str;
        this.cause = th;
    }

    public /* synthetic */ PoiRequestFailure(ErrorType errorType, String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(errorType, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : th);
    }

    public static /* synthetic */ PoiRequestFailure copy$default(PoiRequestFailure poiRequestFailure, ErrorType errorType, String str, Throwable th, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            errorType = poiRequestFailure.errorType;
        }
        if ((i2 & 2) != 0) {
            str = poiRequestFailure.message;
        }
        if ((i2 & 4) != 0) {
            th = poiRequestFailure.cause;
        }
        return poiRequestFailure.copy(errorType, str, th);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ErrorType getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Throwable getCause() {
        return this.cause;
    }

    public final PoiRequestFailure copy(ErrorType errorType, String message, Throwable cause) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        return new PoiRequestFailure(errorType, message, cause);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiRequestFailure)) {
            return false;
        }
        PoiRequestFailure poiRequestFailure = (PoiRequestFailure) other;
        return this.errorType == poiRequestFailure.errorType && Intrinsics.areEqual(this.message, poiRequestFailure.message) && Intrinsics.areEqual(this.cause, poiRequestFailure.cause);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public final ErrorType getErrorType() {
        return this.errorType;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int iHashCode = this.errorType.hashCode() * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th = this.cause;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "PoiRequestFailure(errorType=" + this.errorType + ", message=" + this.message + ", cause=" + this.cause + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
