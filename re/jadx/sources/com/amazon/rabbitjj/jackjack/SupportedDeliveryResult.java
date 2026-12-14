package com.amazon.rabbitjj.jackjack;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JJDataModelTranslator.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/SupportedDeliveryResult;", "", "isSupported", "", "reason", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SupportedDeliveryResult {
    public static final int $stable = 0;
    private final boolean isSupported;
    private final String reason;

    public SupportedDeliveryResult(boolean z2, String str) {
        this.isSupported = z2;
        this.reason = str;
    }

    public static /* synthetic */ SupportedDeliveryResult copy$default(SupportedDeliveryResult supportedDeliveryResult, boolean z2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = supportedDeliveryResult.isSupported;
        }
        if ((i2 & 2) != 0) {
            str = supportedDeliveryResult.reason;
        }
        return supportedDeliveryResult.copy(z2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSupported() {
        return this.isSupported;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final SupportedDeliveryResult copy(boolean isSupported, String reason) {
        return new SupportedDeliveryResult(isSupported, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupportedDeliveryResult)) {
            return false;
        }
        SupportedDeliveryResult supportedDeliveryResult = (SupportedDeliveryResult) other;
        return this.isSupported == supportedDeliveryResult.isSupported && Intrinsics.areEqual(this.reason, supportedDeliveryResult.reason);
    }

    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSupported) * 31;
        String str = this.reason;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isSupported() {
        return this.isSupported;
    }

    public String toString() {
        return "SupportedDeliveryResult(isSupported=" + this.isSupported + ", reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
