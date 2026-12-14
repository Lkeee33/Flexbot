package com.amazon.rabbit.android.business.photos;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CleanUpInstacheckModelAspect.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/business/photos/CleanUpInstacheckModelAspectInput;", "", "stopId", "", "<init>", "(Ljava/lang/String;)V", "getStopId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CleanUpInstacheckModelAspectInput {
    public static final int $stable = 0;
    private final String stopId;

    /* JADX WARN: Multi-variable type inference failed */
    public CleanUpInstacheckModelAspectInput() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public CleanUpInstacheckModelAspectInput(String str) {
        this.stopId = str;
    }

    public /* synthetic */ CleanUpInstacheckModelAspectInput(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str);
    }

    public static /* synthetic */ CleanUpInstacheckModelAspectInput copy$default(CleanUpInstacheckModelAspectInput cleanUpInstacheckModelAspectInput, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cleanUpInstacheckModelAspectInput.stopId;
        }
        return cleanUpInstacheckModelAspectInput.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final CleanUpInstacheckModelAspectInput copy(String stopId) {
        return new CleanUpInstacheckModelAspectInput(stopId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CleanUpInstacheckModelAspectInput) && Intrinsics.areEqual(this.stopId, ((CleanUpInstacheckModelAspectInput) other).stopId);
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        String str = this.stopId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CleanUpInstacheckModelAspectInput(stopId=", this.stopId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
