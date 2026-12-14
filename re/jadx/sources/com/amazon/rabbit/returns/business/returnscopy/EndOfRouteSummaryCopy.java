package com.amazon.rabbit.returns.business.returnscopy;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;

/* JADX INFO: compiled from: CleardeckCopy.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/returns/business/returnscopy/EndOfRouteSummaryCopy;", "", "headerRes", "", "warningRes", "packageCountRes", "alreadyReturnedHeaderRes", "alreadyReturnedBodyRes", "useCleardeckPolicy", "", "<init>", "(IIIIIZ)V", "getHeaderRes", "()I", "getWarningRes", "getPackageCountRes", "getAlreadyReturnedHeaderRes", "getAlreadyReturnedBodyRes", "getUseCleardeckPolicy", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EndOfRouteSummaryCopy {
    private final int alreadyReturnedBodyRes;
    private final int alreadyReturnedHeaderRes;
    private final int headerRes;
    private final int packageCountRes;
    private final boolean useCleardeckPolicy;
    private final int warningRes;

    public EndOfRouteSummaryCopy(int i2, int i3, int i4, int i5, int i6, boolean z2) {
        this.headerRes = i2;
        this.warningRes = i3;
        this.packageCountRes = i4;
        this.alreadyReturnedHeaderRes = i5;
        this.alreadyReturnedBodyRes = i6;
        this.useCleardeckPolicy = z2;
    }

    public static /* synthetic */ EndOfRouteSummaryCopy copy$default(EndOfRouteSummaryCopy endOfRouteSummaryCopy, int i2, int i3, int i4, int i5, int i6, boolean z2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = endOfRouteSummaryCopy.headerRes;
        }
        if ((i7 & 2) != 0) {
            i3 = endOfRouteSummaryCopy.warningRes;
        }
        if ((i7 & 4) != 0) {
            i4 = endOfRouteSummaryCopy.packageCountRes;
        }
        if ((i7 & 8) != 0) {
            i5 = endOfRouteSummaryCopy.alreadyReturnedHeaderRes;
        }
        if ((i7 & 16) != 0) {
            i6 = endOfRouteSummaryCopy.alreadyReturnedBodyRes;
        }
        if ((i7 & 32) != 0) {
            z2 = endOfRouteSummaryCopy.useCleardeckPolicy;
        }
        int i8 = i6;
        boolean z3 = z2;
        return endOfRouteSummaryCopy.copy(i2, i3, i4, i5, i8, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHeaderRes() {
        return this.headerRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWarningRes() {
        return this.warningRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPackageCountRes() {
        return this.packageCountRes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAlreadyReturnedHeaderRes() {
        return this.alreadyReturnedHeaderRes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAlreadyReturnedBodyRes() {
        return this.alreadyReturnedBodyRes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getUseCleardeckPolicy() {
        return this.useCleardeckPolicy;
    }

    public final EndOfRouteSummaryCopy copy(int headerRes, int warningRes, int packageCountRes, int alreadyReturnedHeaderRes, int alreadyReturnedBodyRes, boolean useCleardeckPolicy) {
        return new EndOfRouteSummaryCopy(headerRes, warningRes, packageCountRes, alreadyReturnedHeaderRes, alreadyReturnedBodyRes, useCleardeckPolicy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EndOfRouteSummaryCopy)) {
            return false;
        }
        EndOfRouteSummaryCopy endOfRouteSummaryCopy = (EndOfRouteSummaryCopy) other;
        return this.headerRes == endOfRouteSummaryCopy.headerRes && this.warningRes == endOfRouteSummaryCopy.warningRes && this.packageCountRes == endOfRouteSummaryCopy.packageCountRes && this.alreadyReturnedHeaderRes == endOfRouteSummaryCopy.alreadyReturnedHeaderRes && this.alreadyReturnedBodyRes == endOfRouteSummaryCopy.alreadyReturnedBodyRes && this.useCleardeckPolicy == endOfRouteSummaryCopy.useCleardeckPolicy;
    }

    public final int getAlreadyReturnedBodyRes() {
        return this.alreadyReturnedBodyRes;
    }

    public final int getAlreadyReturnedHeaderRes() {
        return this.alreadyReturnedHeaderRes;
    }

    public final int getHeaderRes() {
        return this.headerRes;
    }

    public final int getPackageCountRes() {
        return this.packageCountRes;
    }

    public final boolean getUseCleardeckPolicy() {
        return this.useCleardeckPolicy;
    }

    public final int getWarningRes() {
        return this.warningRes;
    }

    public int hashCode() {
        return Boolean.hashCode(this.useCleardeckPolicy) + F$$ExternalSyntheticOutline0.m(this.alreadyReturnedBodyRes, F$$ExternalSyntheticOutline0.m(this.alreadyReturnedHeaderRes, F$$ExternalSyntheticOutline0.m(this.packageCountRes, F$$ExternalSyntheticOutline0.m(this.warningRes, Integer.hashCode(this.headerRes) * 31, 31), 31), 31), 31);
    }

    public String toString() {
        int i2 = this.headerRes;
        int i3 = this.warningRes;
        int i4 = this.packageCountRes;
        int i5 = this.alreadyReturnedHeaderRes;
        int i6 = this.alreadyReturnedBodyRes;
        boolean z2 = this.useCleardeckPolicy;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("EndOfRouteSummaryCopy(headerRes=", i2, ", warningRes=", i3, ", packageCountRes=");
        MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", alreadyReturnedHeaderRes=", ", alreadyReturnedBodyRes=", sbM);
        sbM.append(i6);
        sbM.append(", useCleardeckPolicy=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
