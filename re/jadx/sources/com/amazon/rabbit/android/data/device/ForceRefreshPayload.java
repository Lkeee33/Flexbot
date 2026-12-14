package com.amazon.rabbit.android.data.device;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForceRefreshPushNotificationHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ \u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/data/device/ForceRefreshPayload;", "", "enumArray", "", "Lcom/amazon/rabbit/android/data/device/RefreshType;", "<init>", "([Lcom/amazon/rabbit/android/data/device/RefreshType;)V", "getEnumArray", "()[Lcom/amazon/rabbit/android/data/device/RefreshType;", "[Lcom/amazon/rabbit/android/data/device/RefreshType;", "component1", "copy", "([Lcom/amazon/rabbit/android/data/device/RefreshType;)Lcom/amazon/rabbit/android/data/device/ForceRefreshPayload;", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ForceRefreshPayload {
    public static final int $stable = 8;
    private final RefreshType[] enumArray;

    public ForceRefreshPayload(RefreshType[] refreshTypeArr) {
        this.enumArray = refreshTypeArr;
    }

    public static /* synthetic */ ForceRefreshPayload copy$default(ForceRefreshPayload forceRefreshPayload, RefreshType[] refreshTypeArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            refreshTypeArr = forceRefreshPayload.enumArray;
        }
        return forceRefreshPayload.copy(refreshTypeArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RefreshType[] getEnumArray() {
        return this.enumArray;
    }

    public final ForceRefreshPayload copy(RefreshType[] enumArray) {
        return new ForceRefreshPayload(enumArray);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ForceRefreshPayload) && Intrinsics.areEqual(this.enumArray, ((ForceRefreshPayload) other).enumArray);
    }

    public final RefreshType[] getEnumArray() {
        return this.enumArray;
    }

    public int hashCode() {
        RefreshType[] refreshTypeArr = this.enumArray;
        if (refreshTypeArr == null) {
            return 0;
        }
        return Arrays.hashCode(refreshTypeArr);
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ForceRefreshPayload(enumArray=", Arrays.toString(this.enumArray), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
