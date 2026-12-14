package com.amazon.weblab.util;

import a.c$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeblabData.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/amazon/weblab/util/AmazonWeblabResult;", "", "hasError", "", "errorMsg", "", "errorCode", "", "(ZLjava/lang/String;I)V", "getErrorCode", "()I", "setErrorCode", "(I)V", "getErrorMsg", "()Ljava/lang/String;", "setErrorMsg", "(Ljava/lang/String;)V", "getHasError", "()Z", "setHasError", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "Companion", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AmazonWeblabResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int errorCode;
    private String errorMsg;
    private boolean hasError;

    /* JADX INFO: compiled from: WeblabData.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/amazon/weblab/util/AmazonWeblabResult$Companion;", "", "()V", "error", "Lcom/amazon/weblab/util/AmazonWeblabResult;", "message", "", EzetapConstants.CODE, "", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AmazonWeblabResult error(String message, int code) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new AmazonWeblabResult(true, message, code);
        }
    }

    public AmazonWeblabResult(boolean z2, String errorMsg, int i2) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.hasError = z2;
        this.errorMsg = errorMsg;
        this.errorCode = i2;
    }

    public static /* synthetic */ AmazonWeblabResult copy$default(AmazonWeblabResult amazonWeblabResult, boolean z2, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = amazonWeblabResult.hasError;
        }
        if ((i3 & 2) != 0) {
            str = amazonWeblabResult.errorMsg;
        }
        if ((i3 & 4) != 0) {
            i2 = amazonWeblabResult.errorCode;
        }
        return amazonWeblabResult.copy(z2, str, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasError() {
        return this.hasError;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    public final AmazonWeblabResult copy(boolean hasError, String errorMsg, int errorCode) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        return new AmazonWeblabResult(hasError, errorMsg, errorCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmazonWeblabResult)) {
            return false;
        }
        AmazonWeblabResult amazonWeblabResult = (AmazonWeblabResult) other;
        return this.hasError == amazonWeblabResult.hasError && Intrinsics.areEqual(this.errorMsg, amazonWeblabResult.errorMsg) && this.errorCode == amazonWeblabResult.errorCode;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    public int hashCode() {
        return Integer.hashCode(this.errorCode) + c$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.hasError) * 31, 31, this.errorMsg);
    }

    public final void setErrorCode(int i2) {
        this.errorCode = i2;
    }

    public final void setErrorMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMsg = str;
    }

    public final void setHasError(boolean z2) {
        this.hasError = z2;
    }

    public String toString() {
        boolean z2 = this.hasError;
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.errorCode, GraphLocation$$ExternalSyntheticOutline0.m("AmazonWeblabResult(hasError=", ", errorMsg=", this.errorMsg, ", errorCode=", z2));
    }
}
