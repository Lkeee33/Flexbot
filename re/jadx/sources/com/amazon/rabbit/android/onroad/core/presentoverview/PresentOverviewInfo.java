package com.amazon.rabbit.android.onroad.core.presentoverview;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentOverviewContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/presentoverview/PresentOverviewInfo;", "", "infoString", "", "enclosedInInfoBox", "", "<init>", "(Ljava/lang/String;Z)V", "getInfoString", "()Ljava/lang/String;", "getEnclosedInInfoBox", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PresentOverviewInfo {
    private final boolean enclosedInInfoBox;
    private final String infoString;

    public PresentOverviewInfo(String infoString, boolean z2) {
        Intrinsics.checkNotNullParameter(infoString, "infoString");
        this.infoString = infoString;
        this.enclosedInInfoBox = z2;
    }

    public static /* synthetic */ PresentOverviewInfo copy$default(PresentOverviewInfo presentOverviewInfo, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = presentOverviewInfo.infoString;
        }
        if ((i2 & 2) != 0) {
            z2 = presentOverviewInfo.enclosedInInfoBox;
        }
        return presentOverviewInfo.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInfoString() {
        return this.infoString;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnclosedInInfoBox() {
        return this.enclosedInInfoBox;
    }

    public final PresentOverviewInfo copy(String infoString, boolean enclosedInInfoBox) {
        Intrinsics.checkNotNullParameter(infoString, "infoString");
        return new PresentOverviewInfo(infoString, enclosedInInfoBox);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresentOverviewInfo)) {
            return false;
        }
        PresentOverviewInfo presentOverviewInfo = (PresentOverviewInfo) other;
        return Intrinsics.areEqual(this.infoString, presentOverviewInfo.infoString) && this.enclosedInInfoBox == presentOverviewInfo.enclosedInInfoBox;
    }

    public final boolean getEnclosedInInfoBox() {
        return this.enclosedInInfoBox;
    }

    public final String getInfoString() {
        return this.infoString;
    }

    public int hashCode() {
        return Boolean.hashCode(this.enclosedInInfoBox) + (this.infoString.hashCode() * 31);
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("PresentOverviewInfo(infoString=", this.infoString, ", enclosedInInfoBox=", CrashDetailKeys.CLOSED_PARENTHESIS, this.enclosedInInfoBox);
    }
}
