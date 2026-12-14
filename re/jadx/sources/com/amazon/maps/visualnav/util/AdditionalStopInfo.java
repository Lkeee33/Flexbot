package com.amazon.maps.visualnav.util;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationFooterUtil.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/amazon/maps/visualnav/util/AdditionalStopInfo;", "", "specialDescription", "", "stopActionInstruction", "isQCStop", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getSpecialDescription", "()Ljava/lang/String;", "setSpecialDescription", "(Ljava/lang/String;)V", "getStopActionInstruction", "setStopActionInstruction", "()Z", "setQCStop", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "VisualNavigationAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdditionalStopInfo {
    private boolean isQCStop;
    private String specialDescription;
    private String stopActionInstruction;

    public AdditionalStopInfo() {
        this(null, null, false, 7, null);
    }

    public AdditionalStopInfo(String str, String str2, boolean z2) {
        this.specialDescription = str;
        this.stopActionInstruction = str2;
        this.isQCStop = z2;
    }

    public /* synthetic */ AdditionalStopInfo(String str, String str2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? false : z2);
    }

    public static /* synthetic */ AdditionalStopInfo copy$default(AdditionalStopInfo additionalStopInfo, String str, String str2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = additionalStopInfo.specialDescription;
        }
        if ((i2 & 2) != 0) {
            str2 = additionalStopInfo.stopActionInstruction;
        }
        if ((i2 & 4) != 0) {
            z2 = additionalStopInfo.isQCStop;
        }
        return additionalStopInfo.copy(str, str2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSpecialDescription() {
        return this.specialDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStopActionInstruction() {
        return this.stopActionInstruction;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsQCStop() {
        return this.isQCStop;
    }

    public final AdditionalStopInfo copy(String specialDescription, String stopActionInstruction, boolean isQCStop) {
        return new AdditionalStopInfo(specialDescription, stopActionInstruction, isQCStop);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalStopInfo)) {
            return false;
        }
        AdditionalStopInfo additionalStopInfo = (AdditionalStopInfo) other;
        return Intrinsics.areEqual(this.specialDescription, additionalStopInfo.specialDescription) && Intrinsics.areEqual(this.stopActionInstruction, additionalStopInfo.stopActionInstruction) && this.isQCStop == additionalStopInfo.isQCStop;
    }

    public final String getSpecialDescription() {
        return this.specialDescription;
    }

    public final String getStopActionInstruction() {
        return this.stopActionInstruction;
    }

    public int hashCode() {
        String str = this.specialDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stopActionInstruction;
        return Boolean.hashCode(this.isQCStop) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final boolean isQCStop() {
        return this.isQCStop;
    }

    public final void setQCStop(boolean z2) {
        this.isQCStop = z2;
    }

    public final void setSpecialDescription(String str) {
        this.specialDescription = str;
    }

    public final void setStopActionInstruction(String str) {
        this.stopActionInstruction = str;
    }

    public String toString() {
        String str = this.specialDescription;
        String str2 = this.stopActionInstruction;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("AdditionalStopInfo(specialDescription=", str, ", stopActionInstruction=", str2, ", isQCStop="), this.isQCStop, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
