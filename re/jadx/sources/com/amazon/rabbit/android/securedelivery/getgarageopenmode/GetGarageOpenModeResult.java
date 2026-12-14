package com.amazon.rabbit.android.securedelivery.getgarageopenmode;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetGarageOpenModeTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/getgarageopenmode/GetGarageOpenModeResult;", "", "openMode", "", "isAutoOpen", "", "<init>", "(Ljava/lang/String;Z)V", "getOpenMode$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "isAutoOpen$RabbitAndroidSecureDelivery_release", "()Z", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetGarageOpenModeResult {
    private final boolean isAutoOpen;
    private final String openMode;

    public GetGarageOpenModeResult(String openMode, boolean z2) {
        Intrinsics.checkNotNullParameter(openMode, "openMode");
        this.openMode = openMode;
        this.isAutoOpen = z2;
    }

    public /* synthetic */ GetGarageOpenModeResult(String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? Intrinsics.areEqual(str, GetGarageOpenModeTaskKt.OPEN_MODE_AUTO) : z2);
    }

    public static /* synthetic */ GetGarageOpenModeResult copy$default(GetGarageOpenModeResult getGarageOpenModeResult, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getGarageOpenModeResult.openMode;
        }
        if ((i2 & 2) != 0) {
            z2 = getGarageOpenModeResult.isAutoOpen;
        }
        return getGarageOpenModeResult.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getOpenMode() {
        return this.openMode;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getIsAutoOpen() {
        return this.isAutoOpen;
    }

    public final GetGarageOpenModeResult copy(String openMode, boolean isAutoOpen) {
        Intrinsics.checkNotNullParameter(openMode, "openMode");
        return new GetGarageOpenModeResult(openMode, isAutoOpen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetGarageOpenModeResult)) {
            return false;
        }
        GetGarageOpenModeResult getGarageOpenModeResult = (GetGarageOpenModeResult) other;
        return Intrinsics.areEqual(this.openMode, getGarageOpenModeResult.openMode) && this.isAutoOpen == getGarageOpenModeResult.isAutoOpen;
    }

    public final String getOpenMode$RabbitAndroidSecureDelivery_release() {
        return this.openMode;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isAutoOpen) + (this.openMode.hashCode() * 31);
    }

    public final boolean isAutoOpen$RabbitAndroidSecureDelivery_release() {
        return this.isAutoOpen;
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("GetGarageOpenModeResult(openMode=", this.openMode, ", isAutoOpen=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isAutoOpen);
    }
}
