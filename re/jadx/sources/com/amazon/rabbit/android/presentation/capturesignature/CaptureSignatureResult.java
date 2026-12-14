package com.amazon.rabbit.android.presentation.capturesignature;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureSignatureContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0013J+\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureResult;", "", "action", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureAction;", "signatureKey", "", "signatureMetadataKey", "<init>", "(Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureAction;Ljava/lang/String;Ljava/lang/String;)V", "getAction$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureAction;", "getSignatureKey$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "getSignatureMetadataKey$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "component3", "component3$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CaptureSignatureResult {
    public static final int $stable = 0;
    private final CaptureSignatureAction action;
    private final String signatureKey;
    private final String signatureMetadataKey;

    public CaptureSignatureResult(CaptureSignatureAction action, String str, String str2) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.signatureKey = str;
        this.signatureMetadataKey = str2;
    }

    public /* synthetic */ CaptureSignatureResult(CaptureSignatureAction captureSignatureAction, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(captureSignatureAction, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ CaptureSignatureResult copy$default(CaptureSignatureResult captureSignatureResult, CaptureSignatureAction captureSignatureAction, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            captureSignatureAction = captureSignatureResult.action;
        }
        if ((i2 & 2) != 0) {
            str = captureSignatureResult.signatureKey;
        }
        if ((i2 & 4) != 0) {
            str2 = captureSignatureResult.signatureMetadataKey;
        }
        return captureSignatureResult.copy(captureSignatureAction, str, str2);
    }

    /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final CaptureSignatureAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getSignatureKey() {
        return this.signatureKey;
    }

    /* JADX INFO: renamed from: component3$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getSignatureMetadataKey() {
        return this.signatureMetadataKey;
    }

    public final CaptureSignatureResult copy(CaptureSignatureAction action, String signatureKey, String signatureMetadataKey) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new CaptureSignatureResult(action, signatureKey, signatureMetadataKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CaptureSignatureResult)) {
            return false;
        }
        CaptureSignatureResult captureSignatureResult = (CaptureSignatureResult) other;
        return this.action == captureSignatureResult.action && Intrinsics.areEqual(this.signatureKey, captureSignatureResult.signatureKey) && Intrinsics.areEqual(this.signatureMetadataKey, captureSignatureResult.signatureMetadataKey);
    }

    public final CaptureSignatureAction getAction$app_StandaloneDefaultPermProdRelease() {
        return this.action;
    }

    public final String getSignatureKey$app_StandaloneDefaultPermProdRelease() {
        return this.signatureKey;
    }

    public final String getSignatureMetadataKey$app_StandaloneDefaultPermProdRelease() {
        return this.signatureMetadataKey;
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        String str = this.signatureKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.signatureMetadataKey;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        CaptureSignatureAction captureSignatureAction = this.action;
        String str = this.signatureKey;
        String str2 = this.signatureMetadataKey;
        StringBuilder sb = new StringBuilder("CaptureSignatureResult(action=");
        sb.append(captureSignatureAction);
        sb.append(", signatureKey=");
        sb.append(str);
        sb.append(", signatureMetadataKey=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
