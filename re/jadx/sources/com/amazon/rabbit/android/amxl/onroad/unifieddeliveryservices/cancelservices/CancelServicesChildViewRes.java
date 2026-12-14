package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.cancelservices;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CancelServicesContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/cancelservices/CancelServicesChildViewRes;", "", "subtitle", "", "primaryButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSubtitle", "()Ljava/lang/String;", "getPrimaryButtonText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CancelServicesChildViewRes {
    private final String primaryButtonText;
    private final String subtitle;

    public CancelServicesChildViewRes(String subtitle, String str) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.subtitle = subtitle;
        this.primaryButtonText = str;
    }

    public /* synthetic */ CancelServicesChildViewRes(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ CancelServicesChildViewRes copy$default(CancelServicesChildViewRes cancelServicesChildViewRes, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cancelServicesChildViewRes.subtitle;
        }
        if ((i2 & 2) != 0) {
            str2 = cancelServicesChildViewRes.primaryButtonText;
        }
        return cancelServicesChildViewRes.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final CancelServicesChildViewRes copy(String subtitle, String primaryButtonText) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        return new CancelServicesChildViewRes(subtitle, primaryButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancelServicesChildViewRes)) {
            return false;
        }
        CancelServicesChildViewRes cancelServicesChildViewRes = (CancelServicesChildViewRes) other;
        return Intrinsics.areEqual(this.subtitle, cancelServicesChildViewRes.subtitle) && Intrinsics.areEqual(this.primaryButtonText, cancelServicesChildViewRes.primaryButtonText);
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public int hashCode() {
        int iHashCode = this.subtitle.hashCode() * 31;
        String str = this.primaryButtonText;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("CancelServicesChildViewRes(subtitle=", this.subtitle, ", primaryButtonText=", this.primaryButtonText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
